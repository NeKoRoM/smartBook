package androidx.p507navigation;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u000b\u001a\u00020\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0019\b\u0002\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u000f\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010!\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u00178F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR*\u0010(\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00048\u0006@@X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R.\u0010/\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010)8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u00100\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010\u0018R\u0016\u00101\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u0018R6\u00109\u001a\b\u0012\u0002\b\u0003\u0018\u0001022\f\u0010\"\u001a\b\u0012\u0002\b\u0003\u0018\u0001028F@BX\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R.\u0010@\u001a\u0004\u0018\u00010\u00012\b\u0010\"\u001a\u0004\u0018\u00010\u00018F@BX\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006A"}, m150671d2 = {"Landroidx/navigation/NavOptionsBuilder;", "", "<init>", "()V", "", "id", "Lkotlin/Function1;", "Landroidx/navigation/PopUpToBuilder;", "", "Lkotlin/ExtensionFunctionType;", "popUpToBuilder", "c", "(ILkotlin/jvm/functions/Function1;)V", "Landroidx/navigation/AnimBuilder;", "animBuilder", "a", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/navigation/NavOptions;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/navigation/NavOptions;", "Landroidx/navigation/NavOptions$Builder;", "Landroidx/navigation/NavOptions$Builder;", "builder", "", "Z", "getLaunchSingleTop", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Z)V", "launchSingleTop", "<set-?>", "getRestoreState", "g", "restoreState", "value", "I", "getPopUpToId", "()I", "e", "(I)V", "popUpToId", "", "Ljava/lang/String;", "getPopUpToRoute", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "popUpToRoute", "inclusive", "saveState", "Lkotlin/reflect/KClass;", "h", "Lkotlin/reflect/KClass;", "getPopUpToRouteClass", "()Lkotlin/reflect/KClass;", "setPopUpToRouteClass", "(Lkotlin/reflect/KClass;)V", "popUpToRouteClass", "i", "Ljava/lang/Object;", "getPopUpToRouteObject", "()Ljava/lang/Object;", "setPopUpToRouteObject", "(Ljava/lang/Object;)V", "popUpToRouteObject", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@NavOptionsDsl
@SourceDebugExtension
public final class NavOptionsBuilder {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean launchSingleTop;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean restoreState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private String popUpToRoute;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean inclusive;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean saveState;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private KClass popUpToRouteClass;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Object popUpToRouteObject;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final NavOptions.Builder builder = new NavOptions.Builder();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int popUpToId = -1;

    /* JADX INFO: renamed from: f */
    private final void m38843f(String str) {
        if (str != null) {
            if (StringsKt.m158041n0(str)) {
                throw new IllegalArgumentException("Cannot pop up to an empty route");
            }
            this.popUpToRoute = str;
            this.inclusive = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m38844a(Function1 animBuilder) {
        Intrinsics.m151744j(animBuilder, "animBuilder");
        AnimBuilder animBuilder2 = new AnimBuilder();
        animBuilder.invoke(animBuilder2);
        this.builder.m38833b(animBuilder2.getEnter()).m38834c(animBuilder2.getExit()).m38836e(animBuilder2.getPopEnter()).m38837f(animBuilder2.getPopExit());
    }

    /* JADX INFO: renamed from: b */
    public final NavOptions m38845b() {
        NavOptions.Builder builder = this.builder;
        builder.m38835d(this.launchSingleTop);
        builder.m38842l(this.restoreState);
        String str = this.popUpToRoute;
        if (str != null) {
            builder.m38840i(str, this.inclusive, this.saveState);
        } else {
            KClass kClass = this.popUpToRouteClass;
            if (kClass != null) {
                Intrinsics.m151741g(kClass);
                builder.m38841j(kClass, this.inclusive, this.saveState);
            } else {
                Object obj = this.popUpToRouteObject;
                if (obj != null) {
                    Intrinsics.m151741g(obj);
                    builder.m38839h(obj, this.inclusive, this.saveState);
                } else {
                    builder.m38838g(this.popUpToId, this.inclusive, this.saveState);
                }
            }
        }
        return builder.m38832a();
    }

    /* JADX INFO: renamed from: c */
    public final void m38846c(int id, Function1 popUpToBuilder) {
        Intrinsics.m151744j(popUpToBuilder, "popUpToBuilder");
        m38848e(id);
        m38843f(null);
        PopUpToBuilder popUpToBuilder2 = new PopUpToBuilder();
        popUpToBuilder.invoke(popUpToBuilder2);
        this.inclusive = popUpToBuilder2.getInclusive();
        this.saveState = popUpToBuilder2.getSaveState();
    }

    /* JADX INFO: renamed from: d */
    public final void m38847d(boolean z2) {
        this.launchSingleTop = z2;
    }

    /* JADX INFO: renamed from: e */
    public final void m38848e(int i3) {
        this.popUpToId = i3;
        this.inclusive = false;
    }

    /* JADX INFO: renamed from: g */
    public final void m38849g(boolean z2) {
        this.restoreState = z2;
    }
}
