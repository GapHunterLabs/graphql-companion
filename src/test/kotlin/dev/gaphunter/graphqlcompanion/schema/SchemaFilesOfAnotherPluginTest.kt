package dev.gaphunter.graphqlcompanion.schema

import com.intellij.openapi.application.runWriteAction
import com.intellij.openapi.fileTypes.FileType
import com.intellij.openapi.fileTypes.FileTypeManager
import com.intellij.openapi.fileTypes.PlainTextFileType
import com.intellij.testFramework.fixtures.BasePlatformTestCase
import dev.gaphunter.graphqlcompanion.lang.GraphqlFileType

/** With another GraphQL plugin installed the schema files open as that plugin's type; the groups must still list them. */
class SchemaFilesOfAnotherPluginTest : BasePlatformTestCase() {

    private fun associate(type: FileType, extension: String) =
        runWriteAction { FileTypeManager.getInstance().associateExtension(type, extension) }

    override fun tearDown() {
        try {
            associate(GraphqlFileType, "graphql")
            associate(GraphqlFileType, "graphqls")
            runWriteAction { FileTypeManager.getInstance().removeAssociatedExtension(GraphqlFileType, "gql") }
        } finally {
            super.tearDown()
        }
    }

    private fun paths() = ProjectSchemaGroups.detect(project).flatMap { it.filePaths }.sorted()

    fun `test schema files owned by another file type are still grouped`() {
        associate(PlainTextFileType.INSTANCE, "graphql")
        associate(PlainTextFileType.INSTANCE, "graphqls")
        val schema = myFixture.addFileToProject("services/orders/schema/orders.graphqls", "type Order { id: ID! }\n")
        myFixture.addFileToProject("services/users/schema/users.graphql", "type User { id: ID! }\n")
        assertSame("the other type owns the file", PlainTextFileType.INSTANCE, schema.virtualFile.fileType)

        assertEquals(listOf("orders", "users"), ProjectSchemaGroups.detect(project).map { it.name })
        assertEquals(listOf("services/orders/schema/orders.graphqls", "services/users/schema/users.graphql"), paths())
    }

    fun `test a file is listed once when this plugin owns it`() {
        myFixture.addFileToProject("a/schema/one.graphql", "scalar A\n")
        assertEquals(listOf("a/schema/one.graphql"), paths())
    }

    fun `test the extension is matched in any case`() {
        associate(PlainTextFileType.INSTANCE, "graphqls")
        myFixture.addFileToProject("a/schema/ONE.GRAPHQLS", "scalar A\n")
        assertEquals(listOf("a/schema/ONE.GRAPHQLS"), paths())
    }

    fun `test folders and other extensions are left out`() {
        associate(PlainTextFileType.INSTANCE, "graphqls")
        myFixture.addFileToProject("folder.graphqls/notes.txt", "not a schema\n")
        myFixture.addFileToProject("a/schema/one.graphqlx", "not a schema\n")
        myFixture.addFileToProject("a/schema/one.graphqls.txt", "not a schema\n")
        assertEquals(emptyList<String>(), paths())
    }

    fun `test a pattern the user gave to this plugin still counts`() {
        associate(GraphqlFileType, "gql")
        myFixture.addFileToProject("a/schema/one.gql", "scalar A\n")
        assertEquals(listOf("a/schema/one.gql"), paths())
    }
}
