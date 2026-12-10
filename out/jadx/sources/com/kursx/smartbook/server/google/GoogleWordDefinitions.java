package com.kursx.smartbook.server.google;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001\u0011B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\r\u0010\fR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/server/google/GoogleWordDefinitions;", "", "", "word", "partOfSpeech", "", "Lcom/kursx/smartbook/server/google/GoogleWordDefinitions$Definition;", "definitions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Ljava/lang/String;", "c", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "a", "()Ljava/util/List;", "Definition", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class GoogleWordDefinitions {

    @SerializedName("definitions")
    @NotNull
    private final List<Definition> definitions;

    @SerializedName("pos")
    @NotNull
    private final String partOfSpeech;

    @SerializedName("word")
    @NotNull
    private final String word;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\f\u0010\u000bR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/server/google/GoogleWordDefinitions$Definition;", "", "", "", "definition", "synonyms", "categories", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", "c", "a", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Definition {

        @SerializedName("categories")
        @Nullable
        private final List<String> categories;

        @SerializedName("definition")
        @NotNull
        private final List<String> definition;

        @SerializedName("synonyms")
        @Nullable
        private final List<String> synonyms;

        public Definition(List definition, List list, List list2) {
            Intrinsics.m151744j(definition, "definition");
            this.definition = definition;
            this.synonyms = list;
            this.categories = list2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getCategories() {
            return this.categories;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final List getDefinition() {
            return this.definition;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final List getSynonyms() {
            return this.synonyms;
        }
    }

    public GoogleWordDefinitions(String word, String partOfSpeech, List definitions) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(partOfSpeech, "partOfSpeech");
        Intrinsics.m151744j(definitions, "definitions");
        this.word = word;
        this.partOfSpeech = partOfSpeech;
        this.definitions = definitions;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getDefinitions() {
        return this.definitions;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPartOfSpeech() {
        return this.partOfSpeech;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getWord() {
        return this.word;
    }
}
