package com.kursx.smartbook.shared.extensions;

import com.afollestad.materialdialogs.MaterialDialog;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "Lkotlin/Result;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.extensions.ActivityExtensionsKt$execute$1$result$1", m151441f = "ActivityExtensions.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT}, m151443m = "invokeSuspend")
final class ActivityExtensionsKt$execute$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<Object>>, Object> {

    /* JADX INFO: renamed from: l */
    int f118122l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f118123m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function2 f118124n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Ref.ObjectRef f118125o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f118126p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ActivityExtensionsKt$execute$1$result$1(Function2 function2, Ref.ObjectRef objectRef, String str, Continuation continuation) {
        super(2, continuation);
        this.f118124n = function2;
        this.f118125o = objectRef;
        this.f118126p = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m108707k(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, final String str, final int i3) {
        final MaterialDialog materialDialog = (MaterialDialog) objectRef.f175969b;
        if (materialDialog != null) {
            if (!Intrinsics.m151739e(objectRef2.f175969b, str + " " + i3 + "%")) {
                objectRef2.f175969b = str + " " + i3 + "%";
                materialDialog.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String().post(new Runnable() { // from class: com.kursx.smartbook.shared.extensions.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        ActivityExtensionsKt$execute$1$result$1.m108708o(materialDialog, str, i3);
                    }
                });
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m108708o(MaterialDialog materialDialog, String str, int i3) {
        materialDialog.setTitle(str + " " + i3 + "%");
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ActivityExtensionsKt$execute$1$result$1 activityExtensionsKt$execute$1$result$1 = new ActivityExtensionsKt$execute$1$result$1(this.f118124n, this.f118125o, this.f118126p, continuation);
        activityExtensionsKt$execute$1$result$1.f118123m = obj;
        return activityExtensionsKt$execute$1$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ActivityExtensionsKt$execute$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM150685b;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f118122l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Function2 function2 = this.f118124n;
                final Ref.ObjectRef objectRef = this.f118125o;
                final String str = this.f118126p;
                Result.Companion companion = Result.INSTANCE;
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.f175969b = "";
                Function1 function1 = new Function1() { // from class: com.kursx.smartbook.shared.extensions.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ActivityExtensionsKt$execute$1$result$1.m108707k(objectRef, objectRef2, str, ((Integer) obj2).intValue());
                    }
                };
                this.f118122l = 1;
                obj = function2.invoke(function1, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            objM150685b = Result.m150685b(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        return Result.m150684a(objM150685b);
    }
}
