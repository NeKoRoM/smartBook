package com.kursx.smartbook.shared;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.p504lifecycle.LifecycleOwnerKt;
import com.kursx.smartbook.shared.view.SwipeBackLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\t8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/shared/BottomActivity;", "Lcom/kursx/smartbook/shared/BaseActivity;", "<init>", "()V", "", "layoutResID", "", "setContentView", "(I)V", "Landroid/widget/FrameLayout;", "f", "Landroid/widget/FrameLayout;", "q0", "()Landroid/widget/FrameLayout;", "t0", "(Landroid/widget/FrameLayout;)V", "dim", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public class BottomActivity extends BaseActivity {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    protected FrameLayout dim;

    /* JADX INFO: renamed from: com.kursx.smartbook.shared.BottomActivity$setContentView$3 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.shared.BottomActivity$setContentView$3", m151441f = "BottomActivity.kt", m151442l = {41, 44}, m151443m = "invokeSuspend")
    static final class C156033 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f117251l;

        /* JADX INFO: renamed from: m */
        int f117252m;

        /* JADX INFO: renamed from: n */
        Object f117253n;

        /* JADX INFO: renamed from: o */
        int f117254o;

        C156033(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BottomActivity.this.new C156033(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C156033) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x003f  */
        /* JADX WARN: Code duplicated, block: B:17:0x005a A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0058 -> B:18:0x005b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
                int r1 = r8.f117254o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                int r1 = r8.f117252m
                int r4 = r8.f117251l
                java.lang.Object r5 = r8.f117253n
                com.kursx.smartbook.shared.BottomActivity r5 = (com.kursx.smartbook.shared.BottomActivity) r5
                kotlin.ResultKt.m150695b(r9)
                goto L5b
            L1a:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L22:
                kotlin.ResultKt.m150695b(r9)
                goto L34
            L26:
                kotlin.ResultKt.m150695b(r9)
                r8.f117254o = r3
                r4 = 250(0xfa, double:1.235E-321)
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.m158438b(r4, r8)
                if (r9 != r0) goto L34
                return r0
            L34:
                com.kursx.smartbook.shared.BottomActivity r9 = com.kursx.smartbook.shared.BottomActivity.this
                r1 = 30
                r4 = 0
                r5 = r9
                r1 = 0
                r4 = 30
            L3d:
                if (r1 >= r4) goto L5d
                android.widget.FrameLayout r9 = r5.m108190q0()
                float r6 = (float) r1
                r7 = 1120403456(0x42c80000, float:100.0)
                float r6 = r6 / r7
                r9.setAlpha(r6)
                r8.f117253n = r5
                r8.f117251l = r4
                r8.f117252m = r1
                r8.f117254o = r2
                r6 = 10
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.m158438b(r6, r8)
                if (r9 != r0) goto L5b
                return r0
            L5b:
                int r1 = r1 + r3
                goto L3d
            L5d:
                kotlin.Unit r9 = kotlin.Unit.f175455a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.shared.BottomActivity.C156033.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final void m108188r0(BottomActivity bottomActivity, float f3, float f4) {
        bottomActivity.m108190q0().setAlpha(0.3f - f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public static final void m108189s0(BottomActivity bottomActivity, View view) {
        bottomActivity.finish();
    }

    /* JADX INFO: renamed from: q0 */
    protected final FrameLayout m108190q0() {
        FrameLayout frameLayout = this.dim;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.m151734B("dim");
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.view.ComponentActivity, android.app.Activity
    public void setContentView(int layoutResID) {
        setTheme(com.kursx.smartbook.res.R.style.f114271c);
        super.setContentView(R.layout.f117443b);
        LayoutInflater.from(this).inflate(layoutResID, (ViewGroup) findViewById(R.id.f117420d), true);
        m108191t0(new FrameLayout(this));
        m108190q0().setAlpha(0.0f);
        m108190q0().setBackgroundColor(-16777216);
        m108190q0().setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        View decorView = getWindow().getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            viewGroup.addView(m108190q0(), 0);
        }
        View viewFindViewById = findViewById(R.id.f117421e);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        ((SwipeBackLayout) viewFindViewById).setOnSwipeBackListener(new SwipeBackLayout.SwipeBackListener() { // from class: com.kursx.smartbook.shared.f
            @Override // com.kursx.smartbook.shared.view.SwipeBackLayout.SwipeBackListener
            /* JADX INFO: renamed from: a */
            public final void mo108806a(float f3, float f4) {
                BottomActivity.m108188r0(this.f118220a, f3, f4);
            }
        });
        m108190q0().setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.shared.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomActivity.m108189s0(this.f118227b, view);
            }
        });
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new C156033(null), 3, null);
    }

    /* JADX INFO: renamed from: t0 */
    protected final void m108191t0(FrameLayout frameLayout) {
        Intrinsics.m151744j(frameLayout, "<set-?>");
        this.dim = frameLayout;
    }
}
