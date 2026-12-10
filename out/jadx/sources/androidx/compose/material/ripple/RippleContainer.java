package androidx.compose.material.ripple;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\f\u001a\u00020\u0017*\u00020\u0016¢\u0006\u0004\b\f\u0010\u0018J\u0011\u0010\u0019\u001a\u00020\r*\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\u001bR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00170\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\u001b¨\u0006)"}, m150671d2 = {"Landroidx/compose/material/ripple/RippleContainer;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "changed", "", "l", "t", "r", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "onLayout", "(ZIIII)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "requestLayout", "()V", "Landroidx/compose/material/ripple/RippleHostKey;", "Landroidx/compose/material/ripple/RippleHostView;", "(Landroidx/compose/material/ripple/RippleHostKey;)Landroidx/compose/material/ripple/RippleHostView;", "a", "(Landroidx/compose/material/ripple/RippleHostKey;)V", "I", "MaxRippleHosts", "", "c", "Ljava/util/List;", "rippleHosts", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "unusedRippleHosts", "Landroidx/compose/material/ripple/RippleHostMap;", "f", "Landroidx/compose/material/ripple/RippleHostMap;", "rippleHostMap", "g", "nextHostIndex", "material-ripple_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RippleContainer extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int MaxRippleHosts;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List rippleHosts;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List unusedRippleHosts;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final RippleHostMap rippleHostMap;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int nextHostIndex;

    public RippleContainer(Context context) {
        super(context);
        this.MaxRippleHosts = 5;
        ArrayList arrayList = new ArrayList();
        this.rippleHosts = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.unusedRippleHosts = arrayList2;
        this.rippleHostMap = new RippleHostMap();
        setClipChildren(false);
        RippleHostView rippleHostView = new RippleHostView(context);
        addView(rippleHostView);
        arrayList.add(rippleHostView);
        arrayList2.add(rippleHostView);
        this.nextHostIndex = 1;
        setTag(androidx.compose.p005ui.R.id.f25964J, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: a */
    public final void m10639a(RippleHostKey rippleHostKey) {
        rippleHostKey.mo10610x1();
        RippleHostView rippleHostViewM10642b = this.rippleHostMap.m10642b(rippleHostKey);
        if (rippleHostViewM10642b != null) {
            rippleHostViewM10642b.m10648d();
            this.rippleHostMap.m10643c(rippleHostKey);
            this.unusedRippleHosts.add(rippleHostViewM10642b);
        }
    }

    /* JADX INFO: renamed from: b */
    public final RippleHostView m10640b(RippleHostKey rippleHostKey) {
        RippleHostView rippleHostViewM10642b = this.rippleHostMap.m10642b(rippleHostKey);
        if (rippleHostViewM10642b != null) {
            return rippleHostViewM10642b;
        }
        RippleHostView rippleHostView = (RippleHostView) CollectionsKt.m151070O(this.unusedRippleHosts);
        if (rippleHostView == null) {
            if (this.nextHostIndex > CollectionsKt.m151044p(this.rippleHosts)) {
                rippleHostView = new RippleHostView(getContext());
                addView(rippleHostView);
                this.rippleHosts.add(rippleHostView);
            } else {
                rippleHostView = (RippleHostView) this.rippleHosts.get(this.nextHostIndex);
                RippleHostKey rippleHostKeyM10641a = this.rippleHostMap.m10641a(rippleHostView);
                if (rippleHostKeyM10641a != null) {
                    rippleHostKeyM10641a.mo10610x1();
                    this.rippleHostMap.m10643c(rippleHostKeyM10641a);
                    rippleHostView.m10648d();
                }
            }
            int i3 = this.nextHostIndex;
            if (i3 < this.MaxRippleHosts - 1) {
                this.nextHostIndex = i3 + 1;
            } else {
                this.nextHostIndex = 0;
            }
        }
        this.rippleHostMap.m10644d(rippleHostKey, rippleHostView);
        return rippleHostView;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l2, int t2, int r2, int b3) {
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
    }
}
