package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.hr */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\tH\u0016R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000e¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/hr;", "Lcom/ironsource/lg;", "Lcom/ironsource/lg$a;", "", "Lcom/ironsource/lg$b;", "smashes", "", "a", "smash", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "", "", "Ljava/util/Map;", "mShowCountMap", "mMaxAdsPerSessionMap", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13563hr implements InterfaceC13699lg, InterfaceC13699lg.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Map<String, Integer> mShowCountMap = new HashMap();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Map<String, Integer> mMaxAdsPerSessionMap = new HashMap();

    @Override // com.json.InterfaceC13699lg.a
    /* JADX INFO: renamed from: a */
    public void mo95262a(@NotNull InterfaceC13699lg.b smash) {
        Intrinsics.m151744j(smash, "smash");
        synchronized (this) {
            try {
                String strMo94947c = smash.mo94947c();
                if (this.mShowCountMap.containsKey(strMo94947c)) {
                    Map<String, Integer> map = this.mShowCountMap;
                    Integer num = map.get(strMo94947c);
                    Intrinsics.m151741g(num);
                    map.put(strMo94947c, Integer.valueOf(num.intValue() + 1));
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.json.InterfaceC13699lg.a
    /* JADX INFO: renamed from: a */
    public void mo95263a(@NotNull List<? extends InterfaceC13699lg.b> smashes) {
        Intrinsics.m151744j(smashes, "smashes");
        for (InterfaceC13699lg.b bVar : smashes) {
            this.mShowCountMap.put(bVar.mo94947c(), 0);
            this.mMaxAdsPerSessionMap.put(bVar.mo94947c(), Integer.valueOf(bVar.mo94946b()));
        }
    }

    @Override // com.json.InterfaceC13699lg
    /* JADX INFO: renamed from: a */
    public boolean mo95264a() {
        for (String str : this.mMaxAdsPerSessionMap.keySet()) {
            Integer num = this.mShowCountMap.get(str);
            Intrinsics.m151741g(num);
            int iIntValue = num.intValue();
            Integer num2 = this.mMaxAdsPerSessionMap.get(str);
            Intrinsics.m151741g(num2);
            if (iIntValue < num2.intValue()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    @Override // com.json.InterfaceC13699lg
    /* JADX INFO: renamed from: b */
    public boolean mo95265b(@NotNull InterfaceC13699lg.b smash) {
        boolean z2;
        Intrinsics.m151744j(smash, "smash");
        synchronized (this) {
            String strMo94947c = smash.mo94947c();
            if (this.mShowCountMap.containsKey(strMo94947c)) {
                Integer num = this.mShowCountMap.get(strMo94947c);
                Intrinsics.m151741g(num);
                if (num.intValue() >= smash.mo94946b()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
        }
        return z2;
    }
}
