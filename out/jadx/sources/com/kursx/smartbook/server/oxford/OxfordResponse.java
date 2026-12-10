package com.kursx.smartbook.server.oxford;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.dto.ExampleDto;
import com.kursx.smartbook.shared.dto.TranslationDto;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.dto.TranslationVariantDto;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n0\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00110\bj\b\u0012\u0004\u0012\u00020\u0011`\n2\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00140\bj\b\u0012\u0004\u0012\u00020\u0014`\n¢\u0006\u0004\b\u0015\u0010\u0016R.\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0017\u0018\u0001`\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0016R.\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0017\u0018\u0001`\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0016¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/server/oxford/OxfordResponse;", "Lcom/kursx/smartbook/shared/dto/TranslationResponse;", "<init>", "()V", "Lcom/kursx/smartbook/entities/WordTranslator;", "h", "()Lcom/kursx/smartbook/entities/WordTranslator;", "", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "a", "()Ljava/util/List;", "", "c", "()Ljava/util/Set;", "text", "Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Ljava/util/ArrayList;", "Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Entry$Pronunciation;", "f", "()Ljava/util/ArrayList;", "Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result;", "results", "Ljava/util/ArrayList;", "g", "definitions", "e", "Result", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OxfordResponse implements TranslationResponse {

    @SerializedName("definitions")
    @Nullable
    private final ArrayList<Result> definitions;

    @SerializedName("results")
    @Nullable
    private final ArrayList<Result> results;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0013J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR*\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry;", "Lkotlin/collections/ArrayList;", "lexicalEntries", "Ljava/util/ArrayList;", "a", "()Ljava/util/ArrayList;", "LexicalEntry", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class Result {

        @SerializedName("lexicalEntries")
        @NotNull
        private final ArrayList<LexicalEntry> lexicalEntries;

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0003 !\"J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR*\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001d¨\u0006#"}, m150671d2 = {"Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Entry;", "Lkotlin/collections/ArrayList;", "entries", "Ljava/util/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/ArrayList;", "Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$LexicalCategory;", "lexicalCategory", "Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$LexicalCategory;", "e", "()Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$LexicalCategory;", "", "Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Phrase;", "phrasalVerbs", "Ljava/util/List;", "getPhrasalVerbs", "()Ljava/util/List;", "phrases", "getPhrases", "Phrase", "Entry", "LexicalCategory", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class LexicalEntry {

            @SerializedName("entries")
            @NotNull
            private final ArrayList<Entry> entries;

            @SerializedName("lexicalCategory")
            @NotNull
            private final LexicalCategory lexicalCategory;

            @SerializedName("phrasalVerbs")
            @Nullable
            private final List<Phrase> phrasalVerbs;

            @SerializedName("phrases")
            @Nullable
            private final List<Phrase> phrases;

            /* JADX INFO: loaded from: classes5.dex */
            @Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001b\u001cJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR*\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R.\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001`\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Entry;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Entry$Sense;", "Lkotlin/collections/ArrayList;", "senses", "Ljava/util/ArrayList;", "c", "()Ljava/util/ArrayList;", "Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Entry$Pronunciation;", "pronunciations", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "etymologies", "Ljava/util/List;", "getEtymologies", "()Ljava/util/List;", "Pronunciation", "Sense", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
            public static final /* data */ class Entry {

                @SerializedName("etymologies")
                @Nullable
                private final List<String> etymologies;

                @SerializedName("pronunciations")
                @Nullable
                private final ArrayList<Pronunciation> pronunciations;

                @SerializedName("senses")
                @NotNull
                private final ArrayList<Sense> senses;

                /* JADX INFO: loaded from: classes3.dex */
                @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R.\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Entry$Pronunciation;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "audioFile", "Ljava/lang/String;", "a", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "dialects", "Ljava/util/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/ArrayList;", "phoneticSpelling", "c", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
                public static final /* data */ class Pronunciation {

                    @SerializedName("audioFile")
                    @Nullable
                    private final String audioFile;

                    @SerializedName("dialects")
                    @Nullable
                    private final ArrayList<String> dialects;

                    @SerializedName("phoneticSpelling")
                    @NotNull
                    private final String phoneticSpelling;

                    /* JADX INFO: renamed from: a, reason: from getter */
                    public final String getAudioFile() {
                        return this.audioFile;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final ArrayList getDialects() {
                        return this.dialects;
                    }

                    /* JADX INFO: renamed from: c, reason: from getter */
                    public final String getPhoneticSpelling() {
                        return this.phoneticSpelling;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof Pronunciation)) {
                            return false;
                        }
                        Pronunciation pronunciation = (Pronunciation) other;
                        return Intrinsics.m151739e(this.audioFile, pronunciation.audioFile) && Intrinsics.m151739e(this.dialects, pronunciation.dialects) && Intrinsics.m151739e(this.phoneticSpelling, pronunciation.phoneticSpelling);
                    }

                    public int hashCode() {
                        String str = this.audioFile;
                        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                        ArrayList<String> arrayList = this.dialects;
                        return ((iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31) + this.phoneticSpelling.hashCode();
                    }

                    public String toString() {
                        return "Pronunciation(audioFile=" + this.audioFile + ", dialects=" + this.dialects + ", phoneticSpelling=" + this.phoneticSpelling + ")";
                    }
                }

                /* JADX INFO: loaded from: classes9.dex */
                @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0019\u001a\u001bJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R.\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR.\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013¨\u0006\u001c"}, m150671d2 = {"Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Entry$Sense;", "", "", "toString", "()Ljava/lang/String;", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Entry$Sense$Text;", "Lkotlin/collections/ArrayList;", "translations", "Ljava/util/ArrayList;", "g", "()Ljava/util/ArrayList;", "Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Entry$Sense$Example;", "examples", "e", "", "definitions", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/List;", "synonyms", "f", "Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Entry$Sense$SubSense;", "subsenses", "getSubsenses", "Example", "Text", "SubSense", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
                public static class Sense {

                    @SerializedName("definitions")
                    @Nullable
                    private final List<String> definitions;

                    @SerializedName("examples")
                    @Nullable
                    private final ArrayList<Example> examples;

                    @SerializedName("subsenses")
                    @Nullable
                    private final List<SubSense> subsenses;

                    @SerializedName("synonyms")
                    @Nullable
                    private final List<Text> synonyms;

                    @SerializedName("translations")
                    @Nullable
                    private final ArrayList<Text> translations;

                    /* JADX INFO: loaded from: classes11.dex */
                    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004\"\u0004\b\u0010\u0010\u0011R.\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012j\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001`\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Entry$Sense$Example;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "a", "setText", "(Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Entry$Sense$Text;", "Lkotlin/collections/ArrayList;", "translations", "Ljava/util/ArrayList;", "getTranslations", "()Ljava/util/ArrayList;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
                    public static final /* data */ class Example {

                        @SerializedName("text")
                        @NotNull
                        private String text;

                        @SerializedName("translations")
                        @Nullable
                        private final ArrayList<Text> translations;

                        /* JADX INFO: renamed from: a, reason: from getter */
                        public final String getText() {
                            return this.text;
                        }

                        /* JADX INFO: renamed from: b */
                        public final String m106402b() {
                            Text text;
                            String text2;
                            ArrayList<Text> arrayList = this.translations;
                            return (arrayList == null || (text = (Text) CollectionsKt.m151154x0(arrayList, 0)) == null || (text2 = text.getText()) == null) ? "" : text2;
                        }

                        public boolean equals(Object other) {
                            if (this == other) {
                                return true;
                            }
                            if (!(other instanceof Example)) {
                                return false;
                            }
                            Example example = (Example) other;
                            return Intrinsics.m151739e(this.text, example.text) && Intrinsics.m151739e(this.translations, example.translations);
                        }

                        public int hashCode() {
                            int iHashCode = this.text.hashCode() * 31;
                            ArrayList<Text> arrayList = this.translations;
                            return iHashCode + (arrayList == null ? 0 : arrayList.hashCode());
                        }

                        public String toString() {
                            String str = this.text;
                            ArrayList<Text> arrayList = this.translations;
                            if (arrayList == null) {
                                return str;
                            }
                            return ((Object) str) + "\t\t\t- Translations:\n\t\t\t\t" + CollectionsKt.m151091E0(arrayList, ". ", null, null, 0, null, null, 62, null) + "\n";
                        }
                    }

                    /* JADX INFO: loaded from: classes.dex */
                    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Entry$Sense$SubSense;", "Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Entry$Sense;", "", "toString", "()Ljava/lang/String;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
                    public static final class SubSense extends Sense {
                        /* JADX INFO: Access modifiers changed from: private */
                        /* JADX INFO: renamed from: h */
                        public static final CharSequence m106403h(Example it) {
                            Intrinsics.m151744j(it, "it");
                            return it.toString();
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        /* JADX INFO: renamed from: i */
                        public static final CharSequence m106404i(Text it) {
                            Intrinsics.m151744j(it, "it");
                            return it.toString();
                        }

                        @Override // com.kursx.smartbook.server.oxford.OxfordResponse.Result.LexicalEntry.Entry.Sense
                        public String toString() {
                            List definitions = getDefinitions();
                            String str = "";
                            if (definitions != null) {
                                str = ((Object) "") + "\t\t\t\t- Subsense definitions:\n\t\t\t\t" + CollectionsKt.m151091E0(definitions, ", ", null, null, 0, null, null, 62, null) + "\n";
                            }
                            ArrayList examples = getExamples();
                            if (examples != null) {
                                str = ((Object) str) + "\t\t\t\t- Subsense examples:\n\t\t\t\t" + CollectionsKt.m151091E0(examples, ", ", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.server.oxford.h
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OxfordResponse.Result.LexicalEntry.Entry.Sense.SubSense.m106403h((OxfordResponse.Result.LexicalEntry.Entry.Sense.Example) obj);
                                    }
                                }, 30, null) + "\n";
                            }
                            List synonyms = getSynonyms();
                            if (synonyms != null) {
                                str = ((Object) str) + "\t\t\t\t- Subsense synonyms: " + CollectionsKt.m151091E0(synonyms, ", ", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.server.oxford.i
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OxfordResponse.Result.LexicalEntry.Entry.Sense.SubSense.m106404i((OxfordResponse.Result.LexicalEntry.Entry.Sense.Text) obj);
                                    }
                                }, 30, null) + "\n";
                            }
                            return StringsKt.m158048q1(str).toString();
                        }
                    }

                    /* JADX INFO: loaded from: classes10.dex */
                    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Entry$Sense$Text;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "a", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
                    public static final /* data */ class Text {

                        @SerializedName("text")
                        @NotNull
                        private final String text;

                        /* JADX INFO: renamed from: a, reason: from getter */
                        public final String getText() {
                            return this.text;
                        }

                        public boolean equals(Object other) {
                            if (this == other) {
                                return true;
                            }
                            return (other instanceof Text) && Intrinsics.m151739e(this.text, ((Text) other).text);
                        }

                        public int hashCode() {
                            return this.text.hashCode();
                        }

                        public String toString() {
                            return this.text;
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: h */
                    public static final CharSequence m106394h(Example it) {
                        Intrinsics.m151744j(it, "it");
                        return it.getText();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: i */
                    public static final CharSequence m106395i(Text it) {
                        Intrinsics.m151744j(it, "it");
                        return it.toString();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: j */
                    public static final CharSequence m106396j(SubSense it) {
                        Intrinsics.m151744j(it, "it");
                        return it.toString();
                    }

                    /* JADX INFO: renamed from: d, reason: from getter */
                    public final List getDefinitions() {
                        return this.definitions;
                    }

                    /* JADX INFO: renamed from: e, reason: from getter */
                    public final ArrayList getExamples() {
                        return this.examples;
                    }

                    /* JADX INFO: renamed from: f, reason: from getter */
                    public final List getSynonyms() {
                        return this.synonyms;
                    }

                    /* JADX INFO: renamed from: g, reason: from getter */
                    public final ArrayList getTranslations() {
                        return this.translations;
                    }

                    public String toString() {
                        List<String> list = this.definitions;
                        String str = "";
                        if (list != null) {
                            str = ((Object) "") + "\t\t\t- Definitions:\n\t\t\t\t" + CollectionsKt.m151091E0(list, ", ", null, null, 0, null, null, 62, null) + "\n";
                        }
                        ArrayList<Example> arrayList = this.examples;
                        if (arrayList != null) {
                            str = ((Object) str) + "\t\t\t- Examples:\n\t\t\t\t" + CollectionsKt.m151091E0(arrayList, ", ", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.server.oxford.e
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OxfordResponse.Result.LexicalEntry.Entry.Sense.m106394h((OxfordResponse.Result.LexicalEntry.Entry.Sense.Example) obj);
                                }
                            }, 30, null) + "\n";
                        }
                        List<Text> list2 = this.synonyms;
                        if (list2 != null) {
                            str = ((Object) str) + "\t\t\t- Synonyms: " + CollectionsKt.m151091E0(list2, ", ", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.server.oxford.f
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OxfordResponse.Result.LexicalEntry.Entry.Sense.m106395i((OxfordResponse.Result.LexicalEntry.Entry.Sense.Text) obj);
                                }
                            }, 30, null) + "\n";
                        }
                        List<SubSense> list3 = this.subsenses;
                        if (list3 != null) {
                            str = ((Object) str) + "\t\t\t- Subsenses:\n" + CollectionsKt.m151091E0(list3, "\n\t\t\t\t---\n", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.server.oxford.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OxfordResponse.Result.LexicalEntry.Entry.Sense.m106396j((OxfordResponse.Result.LexicalEntry.Entry.Sense.SubSense) obj);
                                }
                            }, 30, null) + "\n";
                        }
                        return StringsKt.m158048q1(str).toString();
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: d */
                public static final CharSequence m106385d(Sense it) {
                    Intrinsics.m151744j(it, "it");
                    return it.toString();
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final ArrayList getPronunciations() {
                    return this.pronunciations;
                }

                /* JADX INFO: renamed from: c, reason: from getter */
                public final ArrayList getSenses() {
                    return this.senses;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Entry)) {
                        return false;
                    }
                    Entry entry = (Entry) other;
                    return Intrinsics.m151739e(this.senses, entry.senses) && Intrinsics.m151739e(this.pronunciations, entry.pronunciations) && Intrinsics.m151739e(this.etymologies, entry.etymologies);
                }

                public int hashCode() {
                    int iHashCode = this.senses.hashCode() * 31;
                    ArrayList<Pronunciation> arrayList = this.pronunciations;
                    int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
                    List<String> list = this.etymologies;
                    return iHashCode2 + (list != null ? list.hashCode() : 0);
                }

                public String toString() {
                    String str;
                    List<String> list = this.etymologies;
                    if (list == null || list.isEmpty()) {
                        str = "";
                    } else {
                        str = "\t\t- Etymologies:\n\t\t\t" + CollectionsKt.m151091E0(this.etymologies, ", ", null, null, 0, null, null, 62, null) + "\n";
                    }
                    if (this.senses.isEmpty()) {
                        return str;
                    }
                    return str + "\t\t- Senses:\n" + CollectionsKt.m151091E0(this.senses, "\n\n", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.server.oxford.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OxfordResponse.Result.LexicalEntry.Entry.m106385d((OxfordResponse.Result.LexicalEntry.Entry.Sense) obj);
                        }
                    }, 30, null);
                }
            }

            /* JADX INFO: loaded from: classes8.dex */
            @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$LexicalCategory;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "id", "Ljava/lang/String;", "getId", "text", "a", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
            public static final /* data */ class LexicalCategory {

                @SerializedName("id")
                @NotNull
                private final String id;

                @SerializedName("text")
                @NotNull
                private final String text;

                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getText() {
                    return this.text;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof LexicalCategory)) {
                        return false;
                    }
                    LexicalCategory lexicalCategory = (LexicalCategory) other;
                    return Intrinsics.m151739e(this.id, lexicalCategory.id) && Intrinsics.m151739e(this.text, lexicalCategory.text);
                }

                public int hashCode() {
                    return (this.id.hashCode() * 31) + this.text.hashCode();
                }

                public String toString() {
                    return this.text;
                }
            }

            /* JADX INFO: loaded from: classes6.dex */
            @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Phrase;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "getText", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
            public static final /* data */ class Phrase {

                @SerializedName("text")
                @NotNull
                private final String text;

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Phrase) && Intrinsics.m151739e(this.text, ((Phrase) other).text);
                }

                public int hashCode() {
                    return this.text.hashCode();
                }

                /* JADX INFO: renamed from: toString, reason: from getter */
                public String getText() {
                    return this.text;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: f */
            public static final CharSequence m106379f(Phrase it) {
                Intrinsics.m151744j(it, "it");
                return it.getText();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: g */
            public static final CharSequence m106380g(Phrase it) {
                Intrinsics.m151744j(it, "it");
                return it.getText();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: h */
            public static final CharSequence m106381h(Entry it) {
                Intrinsics.m151744j(it, "it");
                return it.toString();
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final ArrayList getEntries() {
                return this.entries;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final LexicalCategory getLexicalCategory() {
                return this.lexicalCategory;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LexicalEntry)) {
                    return false;
                }
                LexicalEntry lexicalEntry = (LexicalEntry) other;
                return Intrinsics.m151739e(this.entries, lexicalEntry.entries) && Intrinsics.m151739e(this.lexicalCategory, lexicalEntry.lexicalCategory) && Intrinsics.m151739e(this.phrasalVerbs, lexicalEntry.phrasalVerbs) && Intrinsics.m151739e(this.phrases, lexicalEntry.phrases);
            }

            public int hashCode() {
                int iHashCode = ((this.entries.hashCode() * 31) + this.lexicalCategory.hashCode()) * 31;
                List<Phrase> list = this.phrasalVerbs;
                int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
                List<Phrase> list2 = this.phrases;
                return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
            }

            public String toString() {
                String text = this.lexicalCategory.getText();
                List<Phrase> list = this.phrasalVerbs;
                if (list != null) {
                    text = ((Object) text) + "\n\t- Phrasal verbs: " + CollectionsKt.m151091E0(list, ", ", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.server.oxford.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OxfordResponse.Result.LexicalEntry.m106379f((OxfordResponse.Result.LexicalEntry.Phrase) obj);
                        }
                    }, 30, null);
                }
                List<Phrase> list2 = this.phrases;
                if (list2 != null) {
                    text = ((Object) text) + "\n\t- Phrases: " + CollectionsKt.m151091E0(list2, ", ", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.server.oxford.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OxfordResponse.Result.LexicalEntry.m106380g((OxfordResponse.Result.LexicalEntry.Phrase) obj);
                        }
                    }, 30, null);
                }
                if (this.entries.isEmpty()) {
                    return text;
                }
                return ((Object) text) + "\n" + CollectionsKt.m151091E0(this.entries, "\n", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.server.oxford.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OxfordResponse.Result.LexicalEntry.m106381h((OxfordResponse.Result.LexicalEntry.Entry) obj);
                    }
                }, 30, null);
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ArrayList getLexicalEntries() {
            return this.lexicalEntries;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Result) && Intrinsics.m151739e(this.lexicalEntries, ((Result) other).lexicalEntries);
        }

        public int hashCode() {
            return this.lexicalEntries.hashCode();
        }

        public String toString() {
            return "Result(lexicalEntries=" + this.lexicalEntries + ")";
        }
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: a */
    public List mo106150a() {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        List listN = this.results;
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Result) it.next()).getLexicalEntries().iterator();
            Intrinsics.m151743i(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.m151743i(next, "next(...)");
                Iterator it3 = ((Result.LexicalEntry) next).getEntries().iterator();
                Intrinsics.m151743i(it3, "iterator(...)");
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    Intrinsics.m151743i(next2, "next(...)");
                    Iterator it4 = ((Result.LexicalEntry.Entry) next2).getSenses().iterator();
                    Intrinsics.m151743i(it4, "iterator(...)");
                    while (it4.hasNext()) {
                        Object next3 = it4.next();
                        Intrinsics.m151743i(next3, "next(...)");
                        Result.LexicalEntry.Entry.Sense sense = (Result.LexicalEntry.Entry.Sense) next3;
                        ArrayList translations = sense.getTranslations();
                        int iM108753h = KotlinExtensionsKt.m108753h(translations != null ? Integer.valueOf(translations.size()) : null);
                        if (1 <= iM108753h && iM108753h < 6) {
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList translations2 = sense.getTranslations();
                            Intrinsics.m151741g(translations2);
                            Iterator it5 = translations2.iterator();
                            Intrinsics.m151743i(it5, "iterator(...)");
                            while (it5.hasNext()) {
                                Object next4 = it5.next();
                                Intrinsics.m151743i(next4, "next(...)");
                                Result.LexicalEntry.Entry.Sense.Text text = (Result.LexicalEntry.Entry.Sense.Text) next4;
                                if (hashSet.add(text.getText())) {
                                    arrayList2.add(text.getText());
                                }
                            }
                            arrayList.add(arrayList2);
                        }
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (!((ArrayList) obj).isEmpty()) {
                arrayList3.add(obj);
            }
        }
        return arrayList3;
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: c */
    public Set mo106152c() {
        HashSet hashSet = new HashSet();
        Iterator it = m106372f().iterator();
        Intrinsics.m151743i(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.m151743i(next, "next(...)");
            hashSet.add(((Result.LexicalEntry.Entry.Pronunciation) next).getPhoneticSpelling());
        }
        return hashSet;
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: d */
    public ArrayList mo106153d(String text) {
        Intrinsics.m151744j(text, "text");
        ArrayList arrayList = new ArrayList();
        String strE0 = CollectionsKt.m151091E0(mo106152c(), StringUtils.COMMA, null, null, 0, null, null, 62, null);
        List listN = this.results;
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Result) it.next()).getLexicalEntries().iterator();
            Intrinsics.m151743i(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.m151743i(next, "next(...)");
                Result.LexicalEntry lexicalEntry = (Result.LexicalEntry) next;
                String text2 = lexicalEntry.getLexicalCategory().getText();
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = lexicalEntry.getEntries().iterator();
                Intrinsics.m151743i(it3, "iterator(...)");
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    Intrinsics.m151743i(next2, "next(...)");
                    Iterator it4 = ((Result.LexicalEntry.Entry) next2).getSenses().iterator();
                    Intrinsics.m151743i(it4, "iterator(...)");
                    while (it4.hasNext()) {
                        Object next3 = it4.next();
                        Intrinsics.m151743i(next3, "next(...)");
                        Result.LexicalEntry.Entry.Sense sense = (Result.LexicalEntry.Entry.Sense) next3;
                        Collection translations = sense.getTranslations();
                        if (translations == null) {
                            translations = CollectionsKt.m151042n();
                        }
                        if (!translations.isEmpty()) {
                            Collection collection = translations;
                            Iterator it5 = it3;
                            ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(collection, 10));
                            Iterator it6 = collection.iterator();
                            while (it6.hasNext()) {
                                arrayList3.add(StringExtensionsKt.m108767f(((Result.LexicalEntry.Entry.Sense.Text) it6.next()).getText()));
                            }
                            String strE1 = CollectionsKt.m151091E0(CollectionsKt.m151133m1(arrayList3), "\n", null, null, 0, null, null, 62, null);
                            Iterable examples = sense.getExamples();
                            if (examples == null) {
                                examples = CollectionsKt.m151042n();
                            }
                            Iterable iterable = examples;
                            ArrayList arrayList4 = new ArrayList(CollectionsKt.m151055y(iterable, 10));
                            Iterator it7 = iterable.iterator();
                            while (it7.hasNext()) {
                                arrayList4.add(new ExampleDto(((Result.LexicalEntry.Entry.Sense.Example) it7.next()).getText(), CollectionsKt.m151042n()));
                            }
                            arrayList2.add(new TranslationDto(strE1, text2, null, null, null, arrayList4, null, 92, null));
                            it3 = it5;
                        }
                    }
                }
                TranslationVariantDto translationVariantDto = new TranslationVariantDto(text, arrayList2, text2, strE0, null, null, 48, null);
                if (!translationVariantDto.getTr().isEmpty()) {
                    arrayList.add(translationVariantDto);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final ArrayList getDefinitions() {
        return this.definitions;
    }

    /* JADX INFO: renamed from: f */
    public final ArrayList m106372f() {
        ArrayList arrayList = new ArrayList();
        List listN = this.definitions;
        if (listN == null && (listN = this.results) == null) {
            listN = CollectionsKt.m151042n();
        }
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Result) it.next()).getLexicalEntries().iterator();
            Intrinsics.m151743i(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.m151743i(next, "next(...)");
                arrayList.addAll(((Result.LexicalEntry) next).getEntries());
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it3 = arrayList.iterator();
        Intrinsics.m151743i(it3, "iterator(...)");
        while (it3.hasNext()) {
            Object next2 = it3.next();
            Intrinsics.m151743i(next2, "next(...)");
            Result.LexicalEntry.Entry entry = (Result.LexicalEntry.Entry) next2;
            try {
                List pronunciations = entry.getPronunciations();
                if (pronunciations == null) {
                    pronunciations = CollectionsKt.m151042n();
                }
                hashSet.addAll(pronunciations);
            } catch (NullPointerException e3) {
                String strM87090v = new Gson().m87090v(entry);
                Intrinsics.m151743i(strM87090v, "toJson(...)");
                LoggerKt.m108355b(e3, strM87090v);
            }
        }
        return new ArrayList(hashSet);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final ArrayList getResults() {
        return this.results;
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public WordTranslator getTranslator() {
        return WordTranslator.Oxford;
    }
}
