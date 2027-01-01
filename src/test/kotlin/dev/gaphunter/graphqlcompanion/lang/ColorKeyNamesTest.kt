package dev.gaphunter.graphqlcompanion.lang

import com.intellij.openapi.editor.DefaultLanguageHighlighterColors
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * The name of a color key is shared by the whole IDE. When two plugins register the same name with different defaults,
 * the IDE reports an error against the second one, and a color changed for one plugin changes in the other.
 */
class ColorKeyNamesTest : BasePlatformTestCase() {

    fun `test another GraphQL plugin can register the plain names first`() {
        for (name in PLAIN_NAMES) {
            TextAttributesKey.createTextAttributesKey(name, DefaultLanguageHighlighterColors.LABEL)
        }

        assertEquals(emptySet<String>(), keys().map { it.externalName }.toSet() intersect PLAIN_NAMES)
    }

    fun `test every color key carries the name of this plugin`() {
        val names = keys().map { it.externalName }

        assertEquals(PLAIN_NAMES.size, names.size)
        assertEquals(emptyList<String>(), names.filterNot { it.startsWith("GRAPHQL_COMPANION_") })
        assertEquals("two colors share a name", names.size, names.toSet().size)
    }

    private fun keys(): List<TextAttributesKey> = GraphqlHighlighterColors::class.java.declaredFields
        .filter { it.type == TextAttributesKey::class.java }
        .map { it.isAccessible = true; it.get(GraphqlHighlighterColors) as TextAttributesKey }

    private companion object {
        /** The names used up to 0.1.2. Another GraphQL plugin uses some of them. */
        val PLAIN_NAMES = setOf(
            "GRAPHQL_COMMENT", "GRAPHQL_STRING", "GRAPHQL_NUMBER", "GRAPHQL_KEYWORD", "GRAPHQL_NAME", "GRAPHQL_VARIABLE",
            "GRAPHQL_DIRECTIVE", "GRAPHQL_BRACES", "GRAPHQL_PARENTHESES", "GRAPHQL_BRACKETS", "GRAPHQL_OPERATOR",
            "GRAPHQL_BAD_CHARACTER",
        )
    }
}
