package com.json;

import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.gu */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0006\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/gu;", "Lcom/ironsource/xn;", "", "e", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "com/ironsource/gu$b", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/gu$b;", "visibilityChangeListener", "Lcom/ironsource/iu;", "Lcom/ironsource/iu;", "visibilityChangeObserver", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Landroid/view/View;)V", "f", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13529gu extends AbstractC14259xn {

    /* JADX INFO: renamed from: g */
    @NotNull
    private static final String f100426g = "ViewVisibilityTrigger";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final b visibilityChangeListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final C13602iu visibilityChangeObserver;

    /* JADX INFO: renamed from: com.ironsource.gu$b */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, m150671d2 = {"com/ironsource/gu$b", "Lcom/ironsource/jn;", "", C13588if.f100689k, "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b implements InterfaceC13632jn {
        b() {
        }

        @Override // com.json.InterfaceC13632jn
        /* JADX INFO: renamed from: a */
        public void mo94952a(boolean isVisible) {
            C13529gu.this.m98965a(!isVisible);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13529gu(@NotNull View view) {
        super(false, 1, null);
        Intrinsics.m151744j(view, "view");
        b bVar = new b();
        this.visibilityChangeListener = bVar;
        C13602iu c13602iu = new C13602iu(bVar);
        this.visibilityChangeObserver = c13602iu;
        c13602iu.m95416a(view);
        m98965a(!c13602iu.m95418c());
    }

    @Override // com.json.AbstractC14259xn
    @NotNull
    /* JADX INFO: renamed from: b */
    public String mo94040b() {
        return f100426g;
    }

    /* JADX INFO: renamed from: e */
    public final void m94951e() {
        this.visibilityChangeObserver.m95417b();
    }
}
