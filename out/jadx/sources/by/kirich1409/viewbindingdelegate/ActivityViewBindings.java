package by.kirich1409.viewbindingdelegate;

import androidx.view.ComponentActivity;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a]\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002*\u00020\u00002\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Landroidx/activity/ComponentActivity;", "A", "Landroidx/viewbinding/ViewBinding;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function1;", "", "onViewDestroyed", "viewBinder", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "a", "(Landroidx/activity/ComponentActivity;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "com.github.kirich1409.ViewBindingPropertyDelegate.core"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class ActivityViewBindings {
    /* JADX INFO: renamed from: a */
    public static final ViewBindingProperty m42689a(ComponentActivity componentActivity, Function1 onViewDestroyed, Function1 viewBinder) {
        Intrinsics.m151744j(componentActivity, "<this>");
        Intrinsics.m151744j(onViewDestroyed, "onViewDestroyed");
        Intrinsics.m151744j(viewBinder, "viewBinder");
        return new ActivityViewBindingProperty(onViewDestroyed, false, viewBinder, 2, null);
    }
}
