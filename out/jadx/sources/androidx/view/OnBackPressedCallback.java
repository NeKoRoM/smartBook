package androidx.view;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0006H'¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0014\u0010\u0013R*\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00028G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u0005R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR*\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, m150671d2 = {"Landroidx/activity/OnBackPressedCallback;", "", "", "enabled", "<init>", "(Z)V", "", CampaignEx.JSON_KEY_AD_K, "()V", "Landroidx/activity/BackEventCompat;", "backEvent", "i", "(Landroidx/activity/BackEventCompat;)V", "h", "g", "f", "Landroidx/activity/Cancellable;", "cancellable", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/activity/Cancellable;)V", "l", "value", "a", "Z", "j", "()Z", "m", "isEnabled", "Ljava/util/concurrent/CopyOnWriteArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/concurrent/CopyOnWriteArrayList;", "cancellables", "Lkotlin/Function0;", "c", "Lkotlin/jvm/functions/Function0;", "e", "()Lkotlin/jvm/functions/Function0;", C13832nb.f102296q, "(Lkotlin/jvm/functions/Function0;)V", "enabledChangedCallback", "activity_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class OnBackPressedCallback {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private boolean isEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CopyOnWriteArrayList cancellables = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Function0 enabledChangedCallback;

    public OnBackPressedCallback(boolean z2) {
        this.isEnabled = z2;
    }

    /* JADX INFO: renamed from: d */
    public final void m289d(Cancellable cancellable) {
        Intrinsics.m151744j(cancellable, "cancellable");
        this.cancellables.add(cancellable);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Function0 getEnabledChangedCallback() {
        return this.enabledChangedCallback;
    }

    /* JADX INFO: renamed from: f */
    public void mo291f() {
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo292g();

    /* JADX INFO: renamed from: h */
    public void mo293h(BackEventCompat backEvent) {
        Intrinsics.m151744j(backEvent, "backEvent");
    }

    /* JADX INFO: renamed from: i */
    public void mo294i(BackEventCompat backEvent) {
        Intrinsics.m151744j(backEvent, "backEvent");
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: k */
    public final void m296k() {
        Iterator it = this.cancellables.iterator();
        while (it.hasNext()) {
            ((Cancellable) it.next()).cancel();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m297l(Cancellable cancellable) {
        Intrinsics.m151744j(cancellable, "cancellable");
        this.cancellables.remove(cancellable);
    }

    /* JADX INFO: renamed from: m */
    public final void m298m(boolean z2) {
        this.isEnabled = z2;
        Function0 function0 = this.enabledChangedCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m299n(Function0 function0) {
        this.enabledChangedCallback = function0;
    }
}
