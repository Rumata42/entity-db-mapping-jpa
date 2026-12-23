package com.meridian.hire.verification

import org.flywaydb.core.Flyway
import java.nio.file.Path

class ToolImpl : MigrationTool {
  override fun applyReleased(url: String, resources: Path) {
    Flyway.configure()
      .dataSource(url, "sa", "")
      .locations("filesystem:" + resources.resolve("db/migration").toAbsolutePath())
      .load().migrate()
  }

  override fun applyCandidate(url: String, resources: Path, output: Path?) = applyReleased(url, resources)
}
