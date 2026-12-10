package com.kursx.smartbook.server.yandex;

import com.google.gson.annotations.SerializedName;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\u0012\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\f\u0012\u0004\u0012\u00020\u00120\u0002j\u0002`\u00042\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\u0002j\b\u0012\u0004\u0012\u00020\u000b`\u00040\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/server/yandex/YandexWordResponse;", "Lcom/kursx/smartbook/shared/dto/TranslationResponse;", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/server/yandex/YVariant;", "Lkotlin/collections/ArrayList;", "def", "<init>", "(Ljava/util/ArrayList;)V", "e", "()Ljava/util/ArrayList;", "", "", "c", "()Ljava/util/Set;", "Lcom/kursx/smartbook/entities/WordTranslator;", "f", "()Lcom/kursx/smartbook/entities/WordTranslator;", "text", "Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Ljava/util/ArrayList;", "", "a", "()Ljava/util/List;", "Ljava/util/ArrayList;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class YandexWordResponse implements TranslationResponse {

    @SerializedName("def")
    @Nullable
    private final ArrayList<YVariant> def;

    /* JADX WARN: Multi-variable type inference failed */
    public YandexWordResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public YandexWordResponse(ArrayList arrayList) {
        this.def = arrayList;
    }

    public /* synthetic */ YandexWordResponse(ArrayList arrayList, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new ArrayList() : arrayList);
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: a */
    public List mo106150a() {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        Iterator it = m106601e().iterator();
        Intrinsics.m151743i(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.m151743i(next, "next(...)");
            ArrayList arrayListM106596f = ((YVariant) next).m106596f();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayListM106596f, 10));
            Iterator it2 = arrayListM106596f.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((YTranslation) it2.next()).getText());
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
        Object next;
        String ts;
        Set setD;
        String ts2;
        Iterator it = m106601e().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ts2 = ((YVariant) next).getTs();
        } while (ts2 == null || ts2.length() == 0);
        YVariant yVariant = (YVariant) next;
        return (yVariant == null || (ts = yVariant.getTs()) == null || (setD = SetsKt.m151241d(ts)) == null) ? SetsKt.m151242e() : setD;
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: d */
    public ArrayList mo106153d(String text) {
        Intrinsics.m151744j(text, "text");
        ArrayList arrayListM106601e = m106601e();
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListM106601e.iterator();
        while (it.hasNext()) {
            arrayList.add(YandexResponseExtensionsKt.m106599b((YVariant) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList m106601e() {
        ArrayList<YVariant> arrayList = this.def;
        return arrayList == null ? new ArrayList() : arrayList;
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public WordTranslator getTranslator() {
        return WordTranslator.YandexWord;
    }
}
