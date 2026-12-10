package com.kursx.smartbook.server.languages;

import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.shared.LanguagesSupport;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\rR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/server/languages/DeeplLanguages;", "Lcom/kursx/smartbook/shared/LanguagesSupport;", "<init>", "()V", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "a", "(Lcom/kursx/smartbook/entities/Direction;)Z", "", "", "Ljava/util/Set;", "c", "()Ljava/util/Set;", "fromLanguages", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "toLanguages", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DeeplLanguages implements LanguagesSupport {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Set fromLanguages;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Set toLanguages;

    public DeeplLanguages() {
        String[] strArr = {"BG", "CS", "DA", "DE", "EL", "EN", "ES", "ET", "FI", "FR", "HU", "ID", "IT", "JA", "KO", "LT", "LV", "NL", "PL", "PT", "PT_BR", "RO", "RU", "SK", "SL", "SV", "ZH", "TR", "UK", "ZH"};
        ArrayList arrayList = new ArrayList(30);
        for (int i3 = 0; i3 < 30; i3++) {
            String str = strArr[i3];
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        this.fromLanguages = CollectionsKt.m151147t1(arrayList);
        String[] strArr2 = {"BG", "CS", "DA", "DE", "EL", "EN-GB", "EN-US", "EN", "ES", "ET", "FI", "FR", "HU", "IT", "JA", "LT", "LV", "NL", "PL", "PT", "PT_BR", "PT", "RO", "RU", "SK", "SL", "SV", "ZH", "ID", "TR", "UK", "ZH", "AR"};
        ArrayList arrayList2 = new ArrayList(33);
        for (int i4 = 0; i4 < 33; i4++) {
            String str2 = strArr2[i4];
            Locale locale2 = Locale.getDefault();
            Intrinsics.m151743i(locale2, "getDefault(...)");
            String lowerCase2 = str2.toLowerCase(locale2);
            Intrinsics.m151743i(lowerCase2, "toLowerCase(...)");
            arrayList2.add(lowerCase2);
        }
        this.toLanguages = CollectionsKt.m151147t1(arrayList2);
    }

    @Override // com.kursx.smartbook.shared.LanguagesSupport
    /* JADX INFO: renamed from: a */
    public boolean mo106362a(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        return getFromLanguages().contains(direction.getFrom()) && getToLanguages().contains(direction.getTo());
    }

    @Override // com.kursx.smartbook.shared.LanguagesSupport
    /* JADX INFO: renamed from: b, reason: from getter */
    public Set getToLanguages() {
        return this.toLanguages;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public Set getFromLanguages() {
        return this.fromLanguages;
    }
}
