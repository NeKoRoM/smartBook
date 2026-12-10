package com.kursx.smartbook.server.reverso;

import com.google.android.gms.drive.MetadataChangeSet;
import com.google.gson.annotations.SerializedName;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.shared.dto.TranslationDto;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.dto.TranslationVariantDto;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003()*B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00020\rj\b\u0012\u0004\u0012\u00020\u0002`\u000e0\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00110\rj\b\u0012\u0004\u0012\u00020\u0011`\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R2\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\rj\b\u0012\u0004\u0012\u00020\u001a`\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020!0\rj\b\u0012\u0004\u0012\u00020!`\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001eR*\u0010%\u001a\u0012\u0012\u0004\u0012\u00020$0\rj\b\u0012\u0004\u0012\u00020$`\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\u001eR\u0016\u0010'\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0017¨\u0006+"}, m150671d2 = {"Lcom/kursx/smartbook/server/reverso/ReversoResponse;", "Lcom/kursx/smartbook/shared/dto/TranslationResponse;", "", "text", "<init>", "(Ljava/lang/String;)V", "Lcom/kursx/smartbook/entities/WordTranslator;", "j", "()Lcom/kursx/smartbook/entities/WordTranslator;", "", "h", "()Z", "", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "()Ljava/util/List;", "Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Ljava/util/ArrayList;", "", "c", "()Ljava/util/Set;", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Lcom/kursx/smartbook/server/reverso/ReversoResponse$Translation;", "translations", "Ljava/util/ArrayList;", "g", "()Ljava/util/ArrayList;", "i", "(Ljava/util/ArrayList;)V", "Lcom/kursx/smartbook/server/reverso/ReversoResponse$Context;", "context", "e", "Lcom/kursx/smartbook/server/reverso/ReversoResponse$Suggestion;", "example", "f", "transcription", "Translation", "Context", "Suggestion", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ReversoResponse implements TranslationResponse {

    @SerializedName("context")
    @NotNull
    private final ArrayList<Context> context;

    @SerializedName("example")
    @NotNull
    private final ArrayList<Suggestion> example;

    @SerializedName("text")
    @NotNull
    private final String text;

    @SerializedName("transcription")
    @Nullable
    private final String transcription;

    @SerializedName("translations")
    @NotNull
    private ArrayList<Translation> translations;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/server/reverso/ReversoResponse$Context;", "", "<init>", "()V", "", "source", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "c", "(Ljava/lang/String;)V", "target", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Context {

        @SerializedName("contextSource")
        @NotNull
        private String source = "";

        @SerializedName("contextTarget")
        @NotNull
        private String target = "";

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getTarget() {
            return this.target;
        }

        /* JADX INFO: renamed from: c */
        public final void m106466c(String str) {
            Intrinsics.m151744j(str, "<set-?>");
            this.source = str;
        }

        /* JADX INFO: renamed from: d */
        public final void m106467d(String str) {
            Intrinsics.m151744j(str, "<set-?>");
            this.target = str;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/server/reverso/ReversoResponse$Suggestion;", "", "", "suggestion", "", "count", "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "a", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class Suggestion {

        @SerializedName("count")
        private final int count;

        @SerializedName("suggestion")
        @NotNull
        private final String suggestion;

        public Suggestion(String suggestion, int i3) {
            Intrinsics.m151744j(suggestion, "suggestion");
            this.suggestion = suggestion;
            this.count = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSuggestion() {
            return this.suggestion;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Suggestion)) {
                return false;
            }
            Suggestion suggestion = (Suggestion) other;
            return Intrinsics.m151739e(this.suggestion, suggestion.suggestion) && this.count == suggestion.count;
        }

        public int hashCode() {
            return (this.suggestion.hashCode() * 31) + this.count;
        }

        public String toString() {
            return "Suggestion(suggestion=" + this.suggestion + ", count=" + this.count + ")";
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR2\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u000bj\b\u0012\u0004\u0012\u00020\u0004`\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/server/reverso/ReversoResponse$Translation;", "", "<init>", "()V", "", "partOfSpeech", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "c", "(Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "translation", "Ljava/util/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/util/ArrayList;)V", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Translation {

        @SerializedName("partOfSpeech")
        @NotNull
        private String partOfSpeech = "";

        @SerializedName("translation")
        @NotNull
        private ArrayList<String> translation = new ArrayList<>();

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getPartOfSpeech() {
            return this.partOfSpeech;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ArrayList getTranslation() {
            return this.translation;
        }

        /* JADX INFO: renamed from: c */
        public final void m106472c(String str) {
            Intrinsics.m151744j(str, "<set-?>");
            this.partOfSpeech = str;
        }

        /* JADX INFO: renamed from: d */
        public final void m106473d(ArrayList arrayList) {
            Intrinsics.m151744j(arrayList, "<set-?>");
            this.translation = arrayList;
        }
    }

    public ReversoResponse(String text) {
        Intrinsics.m151744j(text, "text");
        this.text = text;
        this.translations = new ArrayList<>();
        this.context = new ArrayList<>();
        this.example = new ArrayList<>();
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: a */
    public List mo106150a() {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        Iterator<Translation> it = this.translations.iterator();
        Intrinsics.m151743i(it, "iterator(...)");
        while (it.hasNext()) {
            Translation next = it.next();
            Intrinsics.m151743i(next, "next(...)");
            Translation translation = next;
            if (translation.getPartOfSpeech().length() > 0) {
                ArrayList translation2 = translation.getTranslation();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : translation2) {
                    if (!hashSet.contains((String) obj)) {
                        arrayList2.add(obj);
                    }
                }
                hashSet.addAll(arrayList2);
                arrayList.add(ExtensionsKt.m108742n(arrayList2));
            }
        }
        if (arrayList.isEmpty()) {
            Iterator<Translation> it2 = this.translations.iterator();
            Intrinsics.m151743i(it2, "iterator(...)");
            while (it2.hasNext()) {
                Translation next2 = it2.next();
                Intrinsics.m151743i(next2, "next(...)");
                ArrayList translation3 = next2.getTranslation();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : translation3) {
                    if (!hashSet.contains((String) obj2)) {
                        arrayList3.add(obj2);
                    }
                }
                hashSet.addAll(arrayList3);
                arrayList.add(ExtensionsKt.m108742n(arrayList3));
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!((ArrayList) obj3).isEmpty()) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: c */
    public Set mo106152c() {
        Set setD;
        String str = this.transcription;
        return (str == null || (setD = SetsKt.m151241d(str)) == null) ? SetsKt.m151242e() : setD;
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: d */
    public ArrayList mo106153d(String text) {
        Intrinsics.m151744j(text, "text");
        ArrayList arrayList = new ArrayList();
        Iterator<Translation> it = this.translations.iterator();
        Intrinsics.m151743i(it, "iterator(...)");
        while (it.hasNext()) {
            Translation next = it.next();
            Intrinsics.m151743i(next, "next(...)");
            Translation translation = next;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = translation.getTranslation().iterator();
            Intrinsics.m151743i(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next2 = it2.next();
                Intrinsics.m151743i(next2, "next(...)");
                arrayList2.add(new TranslationDto((String) next2, translation.getPartOfSpeech(), null, null, null, null, null, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, null));
            }
            arrayList.add(new TranslationVariantDto(text, arrayList2, translation.getPartOfSpeech(), CollectionsKt.m151091E0(mo106152c(), StringUtils.COMMA, null, null, 0, null, null, 62, null), null, null, 48, null));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final ArrayList getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final ArrayList getExample() {
        return this.example;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final ArrayList getTranslations() {
        return this.translations;
    }

    /* JADX INFO: renamed from: h */
    public boolean m106461h() {
        return this.translations.isEmpty() && this.context.isEmpty() && this.example.isEmpty();
    }

    /* JADX INFO: renamed from: i */
    public final void m106462i(ArrayList arrayList) {
        Intrinsics.m151744j(arrayList, "<set-?>");
        this.translations = arrayList;
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public WordTranslator getTranslator() {
        return WordTranslator.Reverso;
    }
}
