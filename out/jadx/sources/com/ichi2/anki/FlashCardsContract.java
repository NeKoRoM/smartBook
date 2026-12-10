package com.ichi2.anki;

import android.net.Uri;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.model.BaseEntity;

/* JADX INFO: loaded from: classes8.dex */
public class FlashCardsContract {

    /* JADX INFO: renamed from: a */
    public static final Uri f95289a = Uri.parse("content://com.ichi2.anki.flashcards");

    /* JADX INFO: loaded from: classes12.dex */
    public static class AnkiMedia {

        /* JADX INFO: renamed from: a */
        public static final Uri f95290a = Uri.withAppendedPath(FlashCardsContract.f95289a, C14170v8.h.f104142I0);
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class Card {

        /* JADX INFO: renamed from: a */
        public static final String[] f95291a = {"note_id", "ord", "card_name", "deck_id", "question", "answer"};
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class CardTemplate {

        /* JADX INFO: renamed from: a */
        public static final String[] f95292a = {BaseEntity.f107935ID, "model_id", "ord", "card_template_name", "question_format", "answer_format"};
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static class Deck {

        /* JADX INFO: renamed from: a */
        public static final Uri f95293a;

        /* JADX INFO: renamed from: b */
        public static final Uri f95294b;

        /* JADX INFO: renamed from: c */
        public static final String[] f95295c;

        static {
            Uri uri = FlashCardsContract.f95289a;
            f95293a = Uri.withAppendedPath(uri, "decks");
            f95294b = Uri.withAppendedPath(uri, "selected_deck");
            f95295c = new String[]{"deck_name", "deck_id", "deck_count", "options", "deck_dyn", "deck_desc"};
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class Model {

        /* JADX INFO: renamed from: a */
        public static final Uri f95296a = Uri.withAppendedPath(FlashCardsContract.f95289a, "models");

        /* JADX INFO: renamed from: b */
        public static final String[] f95297b = {BaseEntity.f107935ID, "name", "field_names", "num_cards", "css", "deck_id", "sort_field_index", "type", "latex_post", "latex_pre"};
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class Note {

        /* JADX INFO: renamed from: a */
        public static final Uri f95298a;

        /* JADX INFO: renamed from: b */
        public static final Uri f95299b;

        /* JADX INFO: renamed from: c */
        public static final String[] f95300c;

        static {
            Uri uri = FlashCardsContract.f95289a;
            f95298a = Uri.withAppendedPath(uri, "notes");
            f95299b = Uri.withAppendedPath(uri, "notes_v2");
            f95300c = new String[]{BaseEntity.f107935ID, "guid", "mid", "mod", "usn", "tags", "flds", "sfld", "csum", "flags", "data"};
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class ReviewInfo {

        /* JADX INFO: renamed from: a */
        public static final Uri f95301a = Uri.withAppendedPath(FlashCardsContract.f95289a, "schedule");

        /* JADX INFO: renamed from: b */
        public static final String[] f95302b = {"note_id", "ord", "button_count", "next_review_times", "media_files"};
    }
}
