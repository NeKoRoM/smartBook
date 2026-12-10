package com.kursx.smartbook.server.google;

import com.google.gson.annotations.SerializedName;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.shared.dto.SynonymDto;
import com.kursx.smartbook.shared.dto.TranslationDto;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.dto.TranslationVariantDto;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002./B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00130\nj\b\u0012\u0004\u0012\u00020\u0013`\f2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001fR(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010\u001fR$\u0010#\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0017\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010&R(\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001c\u001a\u0004\b)\u0010\u000e\"\u0004\b*\u0010\u001fR(\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001c\u001a\u0004\b,\u0010\u000e\"\u0004\b-\u0010\u001f¨\u00060"}, m150671d2 = {"Lcom/kursx/smartbook/server/google/GoogleWordResponse;", "Lcom/kursx/smartbook/shared/dto/TranslationResponse;", "Lcom/kursx/smartbook/server/google/GoogleWordResponseWrapper;", "wrapper", "<init>", "(Lcom/kursx/smartbook/server/google/GoogleWordResponseWrapper;)V", "Lcom/kursx/smartbook/entities/WordTranslator;", CampaignEx.JSON_KEY_AD_K, "()Lcom/kursx/smartbook/entities/WordTranslator;", "", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "a", "()Ljava/util/List;", "", "c", "()Ljava/util/Set;", "text", "Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Ljava/util/ArrayList;", "word", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "Lcom/kursx/smartbook/server/google/GoogleWordResponse$GoogleWordTranslation;", "translations", "Ljava/util/List;", "i", "setTranslations", "(Ljava/util/List;)V", "examples", "f", "setExamples", "transcription", "h", "setTranscription", "(Ljava/lang/String;)V", "Lcom/kursx/smartbook/server/google/GoogleWordDefinitions;", "definitions", "e", "setDefinitions", "similar", "g", "setSimilar", "GoogleWordTranslation", "Variant", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class GoogleWordResponse implements TranslationResponse {

    @SerializedName("definitions")
    @NotNull
    private List<GoogleWordDefinitions> definitions;

    @SerializedName("examples")
    @NotNull
    private List<String> examples;

    @SerializedName("similar")
    @NotNull
    private List<String> similar;

    @SerializedName("transcription")
    @Nullable
    private String transcription;

    @SerializedName("translations")
    @NotNull
    private List<GoogleWordTranslation> translations;

    @SerializedName("word")
    @NotNull
    private final String word;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\r\u0010\fR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/server/google/GoogleWordResponse$GoogleWordTranslation;", "", "", "word", "partOfSpeech", "", "Lcom/kursx/smartbook/server/google/GoogleWordResponse$Variant;", "variants", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "a", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class GoogleWordTranslation {

        @SerializedName("pos")
        @Nullable
        private final String partOfSpeech;

        @SerializedName("variants")
        @NotNull
        private final List<Variant> variants;

        @SerializedName("word")
        @NotNull
        private final String word;

        public GoogleWordTranslation(String word, String str, List variants) {
            Intrinsics.m151744j(word, "word");
            Intrinsics.m151744j(variants, "variants");
            this.word = word;
            this.partOfSpeech = str;
            this.variants = variants;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getPartOfSpeech() {
            return this.partOfSpeech;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final List getVariants() {
            return this.variants;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getWord() {
            return this.word;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/server/google/GoogleWordResponse$Variant;", "", "", "translation", "", "examples", "", "frequency", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)V", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Ljava/util/List;", "a", "()Ljava/util/List;", "Ljava/lang/Integer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Integer;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Variant {

        @SerializedName("examples")
        @NotNull
        private final List<String> examples;

        @SerializedName("frequency")
        @Nullable
        private final Integer frequency;

        @SerializedName("translation")
        @NotNull
        private final String translation;

        public Variant(String translation, List examples, Integer num) {
            Intrinsics.m151744j(translation, "translation");
            Intrinsics.m151744j(examples, "examples");
            this.translation = translation;
            this.examples = examples;
            this.frequency = num;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getExamples() {
            return this.examples;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Integer getFrequency() {
            return this.frequency;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTranslation() {
            return this.translation;
        }
    }

    public GoogleWordResponse(GoogleWordResponseWrapper wrapper) {
        Intrinsics.m151744j(wrapper, "wrapper");
        this.word = wrapper.getWord();
        List<GoogleWordTranslation> listM106346h = wrapper.getTranslations();
        this.translations = listM106346h == null ? CollectionsKt.m151042n() : listM106346h;
        List<String> listM106343e = wrapper.getExamples();
        this.examples = listM106343e == null ? CollectionsKt.m151042n() : listM106343e;
        this.transcription = wrapper.getTranscription();
        List<GoogleWordDefinitions> listM106342d = wrapper.getDefinitions();
        this.definitions = listM106342d == null ? CollectionsKt.m151042n() : listM106342d;
        List<String> listM106344f = wrapper.getSimilar();
        this.similar = listM106344f == null ? CollectionsKt.m151042n() : listM106344f;
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: a */
    public List mo106150a() {
        HashSet hashSet = new HashSet();
        List<GoogleWordTranslation> list = this.translations;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List listD1 = CollectionsKt.m151116d1(((GoogleWordTranslation) it.next()).getVariants(), new Comparator() { // from class: com.kursx.smartbook.server.google.GoogleWordResponse$getTranslationsList$lambda$4$$inlined$sortedByDescending$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Integer frequency = ((GoogleWordResponse.Variant) obj2).getFrequency();
                    Integer numValueOf = Integer.valueOf(frequency != null ? frequency.intValue() : 0);
                    Integer frequency2 = ((GoogleWordResponse.Variant) obj).getFrequency();
                    return ComparisonsKt.m151394d(numValueOf, Integer.valueOf(frequency2 != null ? frequency2.intValue() : 0));
                }
            });
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listD1, 10));
            Iterator it2 = listD1.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Variant) it2.next()).getTranslation());
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                if (!hashSet.contains((String) obj)) {
                    arrayList3.add(obj);
                }
            }
            hashSet.addAll(arrayList3);
            arrayList.add(ExtensionsKt.m108742n(arrayList3));
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!((ArrayList) obj2).isEmpty()) {
                arrayList4.add(obj2);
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
        for (GoogleWordTranslation googleWordTranslation : this.translations) {
            String partOfSpeech = googleWordTranslation.getPartOfSpeech();
            List<Variant> listD1 = CollectionsKt.m151116d1(googleWordTranslation.getVariants(), new Comparator() { // from class: com.kursx.smartbook.server.google.GoogleWordResponse$getVariants$$inlined$sortedByDescending$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ComparisonsKt.m151394d(((GoogleWordResponse.Variant) obj2).getFrequency(), ((GoogleWordResponse.Variant) obj).getFrequency());
                }
            });
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listD1, 10));
            for (Variant variant : listD1) {
                String translation = variant.getTranslation();
                List examples = variant.getExamples();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(examples, 10));
                Iterator it = examples.iterator();
                while (it.hasNext()) {
                    arrayList3.add(new SynonymDto((String) it.next(), null, null, 6, null));
                }
                arrayList2.add(new TranslationDto(translation, partOfSpeech, null, arrayList3, null, null, (partOfSpeech == null && googleWordTranslation.getVariants().size() == 1) ? 2 : variant.getFrequency(), 52, null));
            }
            arrayList.add(new TranslationVariantDto(text, new ArrayList(arrayList2), partOfSpeech, this.transcription, null, null, 48, null));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getDefinitions() {
        return this.definitions;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getExamples() {
        return this.examples;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final List getSimilar() {
        return this.similar;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getTranscription() {
        return this.transcription;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final List getTranslations() {
        return this.translations;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public WordTranslator getTranslator() {
        return WordTranslator.GoogleWord;
    }
}
