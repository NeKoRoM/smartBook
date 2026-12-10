//! Persistence for global `ReaderSettings` in SQLite.

use core_model::{CoreResult, NarratorMode, ReaderSettings, ReaderTheme};
use rusqlite::{params, OptionalExtension};

use crate::sqlite_schema::map_sql_err;
use crate::sqlite_store::SqliteStore;

impl SqliteStore {
    /// Load saved reader settings, or return defaults if none have been saved yet.
    pub fn get_reader_settings(&self) -> CoreResult<ReaderSettings> {
        let conn = self.lock_conn()?;
        let row = conn
            .query_row(
                "SELECT theme, font_size_sp, line_height, is_page_mode, show_parallel,
                        narrator_mode, narrator_speed, default_source_lang, default_target_lang
                 FROM reader_settings WHERE id = 1",
                [],
                |r| {
                    let theme_str: String = r.get(0)?;
                    let mode_str: String = r.get(5)?;
                    Ok(ReaderSettings {
                        theme: str_to_theme(&theme_str),
                        font_size_sp: r.get::<_, f64>(1)? as f32,
                        line_height: r.get::<_, f64>(2)? as f32,
                        is_page_mode: r.get::<_, i32>(3)? != 0,
                        show_parallel: r.get::<_, i32>(4)? != 0,
                        narrator_mode: str_to_narrator_mode(&mode_str),
                        narrator_speed: r.get::<_, f64>(6)? as f32,
                        default_source_lang: r.get(7)?,
                        default_target_lang: r.get(8)?,
                    })
                },
            )
            .optional()
            .map_err(|err| map_sql_err("get_reader_settings", err))?;

        Ok(row.unwrap_or_default())
    }

    /// Persist `ReaderSettings` in SQLite.
    pub fn save_reader_settings(&self, settings: &ReaderSettings) -> CoreResult<()> {
        let conn = self.lock_conn()?;
        conn.execute(
            "INSERT INTO reader_settings (
                id, theme, font_size_sp, line_height, is_page_mode, show_parallel,
                narrator_mode, narrator_speed, default_source_lang, default_target_lang
             ) VALUES (1, ?1, ?2, ?3, ?4, ?5, ?6, ?7, ?8, ?9)
             ON CONFLICT(id) DO UPDATE SET
                 theme = excluded.theme,
                 font_size_sp = excluded.font_size_sp,
                 line_height = excluded.line_height,
                 is_page_mode = excluded.is_page_mode,
                 show_parallel = excluded.show_parallel,
                 narrator_mode = excluded.narrator_mode,
                 narrator_speed = excluded.narrator_speed,
                 default_source_lang = excluded.default_source_lang,
                 default_target_lang = excluded.default_target_lang",
            params![
                theme_to_str(settings.theme),
                f64::from(settings.font_size_sp),
                f64::from(settings.line_height),
                i32::from(settings.is_page_mode),
                i32::from(settings.show_parallel),
                narrator_mode_to_str(settings.narrator_mode),
                f64::from(settings.narrator_speed),
                settings.default_source_lang,
                settings.default_target_lang,
            ],
        )
        .map_err(|err| map_sql_err("save_reader_settings", err))?;
        Ok(())
    }
}

fn theme_to_str(theme: ReaderTheme) -> &'static str {
    match theme {
        ReaderTheme::Light => "light",
        ReaderTheme::Sepia => "sepia",
        ReaderTheme::Dark => "dark",
        ReaderTheme::Amoled => "amoled",
    }
}

fn str_to_theme(raw: &str) -> ReaderTheme {
    match raw {
        "sepia" => ReaderTheme::Sepia,
        "dark" => ReaderTheme::Dark,
        "amoled" => ReaderTheme::Amoled,
        _ => ReaderTheme::Light,
    }
}

fn narrator_mode_to_str(mode: NarratorMode) -> &'static str {
    match mode {
        NarratorMode::Source => "source",
        NarratorMode::Translation => "translation",
        NarratorMode::SourceAndTranslation => "source_translation",
        NarratorMode::TranslationAndSource => "translation_source",
        NarratorMode::SourceTranslationSource => "source_translation_source",
    }
}

fn str_to_narrator_mode(raw: &str) -> NarratorMode {
    match raw {
        "translation" => NarratorMode::Translation,
        "source_translation" => NarratorMode::SourceAndTranslation,
        "translation_source" => NarratorMode::TranslationAndSource,
        "source_translation_source" => NarratorMode::SourceTranslationSource,
        _ => NarratorMode::Source,
    }
}
