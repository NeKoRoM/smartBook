package com.kursx.smartbook.server.yandex;

import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.shared.LanguagesSupport;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\rR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/server/yandex/YandexWordLanguages;", "Lcom/kursx/smartbook/shared/LanguagesSupport;", "<init>", "()V", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "a", "(Lcom/kursx/smartbook/entities/Direction;)Z", "", "", "Ljava/util/Set;", "getFromLanguages", "()Ljava/util/Set;", "fromLanguages", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "toLanguages", "c", "Companion", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class YandexWordLanguages implements LanguagesSupport {

    /* JADX INFO: renamed from: d */
    private static final ArrayList f115177d = CollectionsKt.m151036h("be-ru", "bg-ru", "cs-en", "cs-ru", "da-en", "da-ru", "de-de", "de-en", "de-ru", "de-tr", "el-en", "el-ru", "en-cs", "en-da", "en-de", "en-el", "en-es", "en-et", "en-fi", "en-fr", "en-it", "en-lt", "en-lv", "en-nl", "en-no", "en-pt", "en-pt_br", "en-ru", "en-sk", "en-sv", "en-tr", "en-uk", "es-en", "es-ru", "et-en", "et-ru", "fi-en", "fi-ru", "fr-en", "fr-ru", "hu-ru", "it-en", "it-ru", "lt-en", "lt-lt", "lt-ru", "lv-en", "lv-ru", "mhr-ru", "mrj-ru", "nl-en", "nl-ru", "no-en", "no-ru", "pl-ru", "pt-en", "pt-ru", "ru-be", "ru-bg", "ru-cs", "ru-da", "ru-de", "ru-el", "ru-en", "ru-es", "ru-et", "ru-fi", "ru-fr", "ru-hu", "ru-it", "ru-lt", "ru-lv", "ru-mhr", "ru-mrj", "ru-nl", "ru-no", "ru-pl", "ru-pt", "ru-pt_br", "ru-ru", "ru-sk", "ru-sv", "ru-tr", "ru-tt", "ru-uk", "ru-zh", "sk-en", "sk-ru", "sv-en", "sv-ru", "tr-de", "tr-en", "tr-ru", "tt-ru", "uk-en", "uk-ru", "zh-ru");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Set fromLanguages;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Set toLanguages;

    public YandexWordLanguages() {
        ArrayList arrayList = f115177d;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((String) StringsKt.m157995O0((String) it.next(), new String[]{"-"}, false, 0, 6, null).get(0));
        }
        this.fromLanguages = CollectionsKt.m151147t1(arrayList2);
        ArrayList arrayList3 = f115177d;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.m151055y(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add((String) StringsKt.m157995O0((String) it2.next(), new String[]{"-"}, false, 0, 6, null).get(1));
        }
        this.toLanguages = CollectionsKt.m151147t1(arrayList4);
    }

    @Override // com.kursx.smartbook.shared.LanguagesSupport
    /* JADX INFO: renamed from: a */
    public boolean mo106362a(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        return f115177d.contains(direction.getValue());
    }

    @Override // com.kursx.smartbook.shared.LanguagesSupport
    /* JADX INFO: renamed from: b, reason: from getter */
    public Set getToLanguages() {
        return this.toLanguages;
    }
}
