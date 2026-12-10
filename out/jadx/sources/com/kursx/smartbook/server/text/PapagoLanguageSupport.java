package com.kursx.smartbook.server.text;

import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.shared.LanguagesSupport;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\rR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/server/text/PapagoLanguageSupport;", "Lcom/kursx/smartbook/shared/LanguagesSupport;", "<init>", "()V", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "a", "(Lcom/kursx/smartbook/entities/Direction;)Z", "", "", "Ljava/util/Set;", "getFromLanguages", "()Ljava/util/Set;", "fromLanguages", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "toLanguages", "c", "Companion", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PapagoLanguageSupport implements LanguagesSupport {

    /* JADX INFO: renamed from: d */
    private static final List f115002d = CollectionsKt.m151045q("ko-en", "ko-zh-CN", "ko-zh-TW", "ko-es", "ko-fr", "ko-vi", "ko-th", "ko-id", "ko-ru", "ko-ja", "ko-de", "ko-it", "en-ko", "en-zh-CN", "en-zh-TW", "en-es", "en-fr", "en-vi", "en-th", "en-id", "en-ru", "en-ja", "en-hi", "en-pt", "en-de", "en-it", "zh-CN-ko", "zh-CN-en", "zh-CN-zh-TW", "zh-CN-ja", "zh-TW-ko", "zh-TW-en", "zh-TW-zh-CN", "zh-TW-ja", "es-ko", "es-en", "fr-ko", "fr-en", "fr-ja", "vi-ko", "vi-en", "vi-ja", "th-ko", "th-en", "th-ja", "id-ko", "id-en", "id-ja", "ru-ko", "ru-en", "ja-ko", "ja-en", "ja-zh-CN", "ja-zh-TW", "ja-fr", "ja-vi", "ja-th", "ja-id", "hi-en", "pt-en", "de-ko", "de-en", "it-ko", "it-en");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Set fromLanguages;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Set toLanguages;

    public PapagoLanguageSupport() {
        List list = f115002d;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) StringsKt.m157995O0((String) it.next(), new String[]{"-"}, false, 0, 6, null).get(0));
        }
        this.fromLanguages = CollectionsKt.m151147t1(arrayList);
        List list2 = f115002d;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add((String) StringsKt.m157995O0((String) it2.next(), new String[]{"-"}, false, 0, 6, null).get(1));
        }
        this.toLanguages = CollectionsKt.m151147t1(arrayList2);
    }

    @Override // com.kursx.smartbook.shared.LanguagesSupport
    /* JADX INFO: renamed from: a */
    public boolean mo106362a(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        return f115002d.contains(direction.getValue());
    }

    @Override // com.kursx.smartbook.shared.LanguagesSupport
    /* JADX INFO: renamed from: b, reason: from getter */
    public Set getToLanguages() {
        return this.toLanguages;
    }
}
