package com.kursx.smartbook.server.p220ai;

import com.google.gson.annotations.SerializedName;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.shared.dto.TranslationDto;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.dto.TranslationVariantDto;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.p420ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\t\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b0\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u0006j\b\u0012\u0004\u0012\u00020\u000f`\b2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015R\"\u0010!\u001a\u00020\u00028\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u0004\"\u0004\b\u001f\u0010 ¨\u0006\""}, m150671d2 = {"Lcom/kursx/smartbook/server/ai/AiResponse;", "Lcom/kursx/smartbook/shared/dto/TranslationResponse;", "Lcom/kursx/smartbook/entities/WordTranslator;", CampaignEx.JSON_KEY_AD_K, "()Lcom/kursx/smartbook/entities/WordTranslator;", "", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "a", "()Ljava/util/List;", "", "c", "()Ljava/util/Set;", "text", "Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Ljava/util/ArrayList;", "translation", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "translations", "h", "transcriptions", "Ljava/util/Set;", "f", "initial", "e", "Lcom/kursx/smartbook/entities/WordTranslator;", "i", "j", "(Lcom/kursx/smartbook/entities/WordTranslator;)V", "translator", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AiResponse implements TranslationResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public transient WordTranslator translator;

    @SerializedName("initial")
    @Nullable
    private final String initial;

    @SerializedName("transcriptions")
    @Nullable
    private final Set<String> transcriptions;

    @SerializedName("translation")
    @NotNull
    private final String translation;

    @SerializedName("translations")
    @NotNull
    private final String translations;

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: a */
    public List mo106150a() {
        List listO0 = StringsKt.m157995O0(this.translations, new String[]{StringUtils.COMMA}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String lowerCase = StringsKt.m158044o1((String) it.next()).toString().toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            arrayList2.add(lowerCase);
        }
        ArrayList arrayListM108742n = ExtensionsKt.m108742n(arrayList2);
        if (this.translation.length() <= 0) {
            return CollectionsKt.m151033e(arrayListM108742n);
        }
        List listQ = CollectionsKt.m151045q(arrayListM108742n, CollectionsKt.m151036h(this.translation));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listQ) {
            if (!((ArrayList) obj2).isEmpty()) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: c */
    public Set mo106152c() {
        Set<String> set = this.transcriptions;
        return set == null ? SetsKt.m151242e() : set;
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: d */
    public ArrayList mo106153d(String text) {
        Intrinsics.m151744j(text, "text");
        ArrayList arrayList = new ArrayList();
        List listA = CollectionsKt.m151054A(mo106150a());
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            arrayList2.add(lowerCase);
        }
        for (String str : CollectionsKt.m151086e0(arrayList2)) {
            Intrinsics.m151741g(str);
            arrayList.add(new TranslationDto(str, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null));
        }
        Set<String> set = this.transcriptions;
        return CollectionsKt.m151036h(new TranslationVariantDto(text, arrayList, null, set != null ? CollectionsKt.m151091E0(set, StringUtils.COMMA, null, null, 0, null, null, 62, null) : null, null, null, 52, null));
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getInitial() {
        return this.initial;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Set getTranscriptions() {
        return this.transcriptions;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getTranslations() {
        return this.translations;
    }

    /* JADX INFO: renamed from: i */
    public final WordTranslator m106158i() {
        WordTranslator wordTranslator = this.translator;
        if (wordTranslator != null) {
            return wordTranslator;
        }
        Intrinsics.m151734B("translator");
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final void m106159j(WordTranslator wordTranslator) {
        Intrinsics.m151744j(wordTranslator, "<set-?>");
        this.translator = wordTranslator;
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public WordTranslator getTranslator() {
        return m106158i();
    }
}
