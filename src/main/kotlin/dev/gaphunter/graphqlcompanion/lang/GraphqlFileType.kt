package dev.gaphunter.graphqlcompanion.lang

import com.intellij.openapi.fileTypes.LanguageFileType
import javax.swing.Icon

/**
 * Deliberately plain extension-based registration (plugin.xml
 * `<fileType>` with `extensions="graphql;graphqls"`), NOT a
 * FileTypeOverrider/FileTypeIdentifiableByVirtualFile -- unlike
 * nginx-companion's `.conf` (contested by bundled TextMate), no bundled
 * plugin claims `.graphql`/`.graphqls`, so there's no priority race to
 * win and no reason to take on that extra complexity/gotcha surface.
 *
 * The name is the plugin's own: file type names are shared by the whole
 * IDE, and two plugins that register the same one ("GraphQL") are
 * reported as a conflict that ends with one of them disabled. With a
 * distinct name both stay enabled, and the IDE gives each extension to
 * one of them. The File Types list shows the description, so it names
 * the plugin too.
 */
object GraphqlFileType : LanguageFileType(GraphqlLanguage) {
    override fun getName(): String = "GraphQL Companion"
    override fun getDescription(): String = "GraphQL schema or query document (GraphQL Companion)"
    override fun getDefaultExtension(): String = "graphql"
    override fun getIcon(): Icon? = null
}
