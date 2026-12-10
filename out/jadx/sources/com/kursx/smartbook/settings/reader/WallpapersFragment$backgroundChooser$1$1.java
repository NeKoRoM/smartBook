package com.kursx.smartbook.settings.reader;

import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.common.files.ContentManager;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.R;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.reader.WallpapersFragment$backgroundChooser$1$1", m151441f = "WallpapersFragment.kt", m151442l = {153, 156}, m151443m = "invokeSuspend")
final class WallpapersFragment$backgroundChooser$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f116463l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Uri f116464m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WallpapersFragment f116465n;

    /* JADX INFO: renamed from: com.kursx.smartbook.settings.reader.WallpapersFragment$backgroundChooser$1$1$2 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.settings.reader.WallpapersFragment$backgroundChooser$1$1$2", m151441f = "WallpapersFragment.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C155182 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f116466l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ WallpapersFragment f116467m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C155182(WallpapersFragment wallpapersFragment, Continuation continuation) {
            super(2, continuation);
            this.f116467m = wallpapersFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C155182(this.f116467m, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C155182) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f116466l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            this.f116467m.m107574c0();
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WallpapersFragment$backgroundChooser$1$1(Uri uri, WallpapersFragment wallpapersFragment, Continuation continuation) {
        super(2, continuation);
        this.f116464m = uri;
        this.f116465n = wallpapersFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final File m107581i(WallpapersFragment wallpapersFragment, String str) {
        FilesManager filesManagerM107576Y = wallpapersFragment.m107576Y();
        Context contextRequireContext = wallpapersFragment.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        return filesManagerM107576Y.m101110e(contextRequireContext);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WallpapersFragment$backgroundChooser$1$1(this.f116464m, this.f116465n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WallpapersFragment$backgroundChooser$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f116463l;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    ResultKt.m150695b(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            ContentManager contentManager = ContentManager.f107101a;
            Uri uri = this.f116464m;
            Context contextRequireContext = this.f116465n.requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            final WallpapersFragment wallpapersFragment = this.f116465n;
            Function1 function1 = new Function1() { // from class: com.kursx.smartbook.settings.reader.u
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return WallpapersFragment$backgroundChooser$1$1.m107581i(wallpapersFragment, (String) obj2);
                }
            };
            this.f116463l = 1;
            if (contentManager.m101081c(uri, contextRequireContext, function1, this) == objF) {
                return objF;
            }
            MainCoroutineDispatcher mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
            C155182 c155182 = new C155182(this.f116465n, null);
            this.f116463l = 2;
            if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c, c155182, this) == objF) {
                return objF;
            }
        } catch (IOException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            FragmentActivity fragmentActivityRequireActivity = this.f116465n.requireActivity();
            Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.kursx.smartbook.settings.reader.InterfaceSettingsActivity");
            ((InterfaceSettingsActivity) fragmentActivityRequireActivity).mo102079B(R.string.f117566L7);
        }
        return Unit.f175455a;
    }
}
