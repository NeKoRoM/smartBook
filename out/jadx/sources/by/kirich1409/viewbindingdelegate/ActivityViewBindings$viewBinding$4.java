package by.kirich1409.viewbindingdelegate;

import android.app.Activity;
import android.view.View;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
@SourceDebugExtension
public final /* synthetic */ class ActivityViewBindings$viewBinding$4 extends FunctionReferenceImpl implements Function1<Activity, View> {

    /* JADX INFO: renamed from: b */
    public static final ActivityViewBindings$viewBinding$4 f49679b = new ActivityViewBindings$viewBinding$4();

    public ActivityViewBindings$viewBinding$4() {
        super(1, UtilsKt.class, "findRootView", "findRootView(Landroid/app/Activity;)Landroid/view/View;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final View invoke(Activity p2) {
        Intrinsics.m151744j(p2, "p0");
        return UtilsKt.m42739b(p2);
    }
}
