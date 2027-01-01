package dev.gaphunter.graphqlcompanion.lang

import com.intellij.openapi.fileTypes.FileTypeManager
import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * File type names are shared by the whole IDE. Two plugins that register the same one are reported as a
 * conflict, and the IDE asks the user to disable one of them.
 */
class FileTypeNameTest : BasePlatformTestCase() {

    fun `test the file type carries the name of this plugin`() {
        assertEquals("GraphQL Companion", GraphqlFileType.name)
        assertSame(GraphqlFileType, FileTypeManager.getInstance().findFileTypeByName("GraphQL Companion"))
    }

    fun `test the plain name is free for another plugin`() {
        assertNull(FileTypeManager.getInstance().findFileTypeByName("GraphQL"))
    }

    fun `test the description tells this plugin apart in the File Types list`() {
        assertTrue(GraphqlFileType.description, GraphqlFileType.description.contains("GraphQL Companion"))
    }

    fun `test the plugin still opens its two extensions when it is the only one`() {
        val types = FileTypeManager.getInstance()
        for (name in listOf("schema.graphql", "schema.graphqls", "SCHEMA.GRAPHQLS")) {
            assertSame(name, GraphqlFileType, types.getFileTypeByFileName(name))
        }
        for (name in listOf("schema.graphqlx", "graphql", "schema.graphql.txt")) {
            assertNotSame(name, GraphqlFileType, types.getFileTypeByFileName(name))
        }
    }
}
