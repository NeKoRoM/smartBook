package com.json;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.p6 */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/p6;", "Landroid/widget/FrameLayout;", "Lcom/ironsource/du;", "a", "Lcom/ironsource/du;", "getViewBinder", "()Lcom/ironsource/du;", "viewBinder", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13901p6 extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13411du viewBinder;

    /* JADX INFO: renamed from: com.ironsource.p6$a */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, m150671d2 = {"com/ironsource/p6$a", "Lcom/ironsource/du;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/widget/FrameLayout$LayoutParams;", "layoutParams", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    @SourceDebugExtension
    public static final class a implements InterfaceC13411du {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m97378a(View view, C13901p6 this$0) {
            Intrinsics.m151744j(this$0, "this$0");
            if (view != null) {
                this$0.removeView(view);
            }
        }

        @Override // com.json.InterfaceC13411du
        /* JADX INFO: renamed from: a */
        public void mo94335a(@NotNull View view, @NotNull FrameLayout.LayoutParams layoutParams) {
            Intrinsics.m151744j(view, "view");
            Intrinsics.m151744j(layoutParams, "layoutParams");
            final View childAt = C13901p6.this.getChildAt(0);
            C13901p6.this.addView(view, layoutParams);
            final C13901p6 c13901p6 = C13901p6.this;
            c13901p6.postDelayed(new Runnable() { // from class: com.ironsource.lz
                @Override // java.lang.Runnable
                public final void run() {
                    C13901p6.a.m97378a(childAt, c13901p6);
                }
            }, 1000L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13901p6(@NotNull Context context) {
        super(context);
        Intrinsics.m151744j(context, "context");
        this.viewBinder = new a();
    }

    @NotNull
    public final InterfaceC13411du getViewBinder() {
        return this.viewBinder;
    }
}
