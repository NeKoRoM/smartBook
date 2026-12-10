//! Text-to-speech utterance queue builder supporting all 5 SmartBook narrator modes.

use core_model::NarratorMode;

use crate::reader_session::ReaderChapterView;

/// Single TTS utterance item corresponding to a chapter paragraph.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct TtsItem {
    pub chapter_path: String,
    pub paragraph_index: u32,
    pub text: String,
    pub language: String,
}

/// Build an ordered list of speakable source-language TTS items starting from `start_paragraph`.
pub fn build_tts_queue(chapter: &ReaderChapterView, start_paragraph: u32) -> Vec<TtsItem> {
    build_tts_queue_with_mode(chapter, start_paragraph, NarratorMode::Source)
}

/// Build a TTS queue according to SmartBook's `NarratorMode` (source, translation, or alternating).
pub fn build_tts_queue_with_mode(
    chapter: &ReaderChapterView,
    start_paragraph: u32,
    mode: NarratorMode,
) -> Vec<TtsItem> {
    let mut items = Vec::new();
    for p in chapter
        .paragraphs
        .iter()
        .filter(|p| p.index >= start_paragraph)
    {
        let src = p.original.trim();
        let trg = p.translation.as_deref().map(str::trim).unwrap_or("");

        let make_src = || {
            if src.is_empty() {
                None
            } else {
                Some(TtsItem {
                    chapter_path: chapter.chapter_path.clone(),
                    paragraph_index: p.index,
                    text: src.to_string(),
                    language: chapter.source_lang.clone(),
                })
            }
        };
        let make_trg = || {
            if trg.is_empty() {
                None
            } else {
                Some(TtsItem {
                    chapter_path: chapter.chapter_path.clone(),
                    paragraph_index: p.index,
                    text: trg.to_string(),
                    language: chapter.target_lang.clone(),
                })
            }
        };

        match mode {
            NarratorMode::Source => {
                if let Some(s) = make_src() {
                    items.push(s);
                }
            }
            NarratorMode::Translation => {
                if let Some(t) = make_trg().or_else(make_src) {
                    items.push(t);
                }
            }
            NarratorMode::SourceAndTranslation => {
                if let Some(s) = make_src() {
                    items.push(s);
                }
                if let Some(t) = make_trg() {
                    items.push(t);
                }
            }
            NarratorMode::TranslationAndSource => {
                if let Some(t) = make_trg() {
                    items.push(t);
                }
                if let Some(s) = make_src() {
                    items.push(s);
                }
            }
            NarratorMode::SourceTranslationSource => {
                if let Some(s) = make_src() {
                    items.push(s.clone());
                    if let Some(t) = make_trg() {
                        items.push(t);
                        items.push(s);
                    }
                }
            }
        }
    }
    items
}
