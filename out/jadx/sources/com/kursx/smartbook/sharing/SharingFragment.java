package com.kursx.smartbook.sharing;

import android.content.Context;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.android.gms.common.Scopes;
import com.json.C13832nb;
import com.json.C14330zk;
import com.json.InterfaceC13347c3;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.server.DirectionsController;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.Sharing;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.sharing.databinding.FragmentSharingBinding;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010L\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010T\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010\\\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u001b\u0010b\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a¨\u0006c"}, m150671d2 = {"Lcom/kursx/smartbook/sharing/SharingFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Lcom/kursx/smartbook/server/Sharing;", "sharing", "", "clicks", "", "c0", "(Lcom/kursx/smartbook/server/Sharing;I)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "v", "onClick", "(Landroid/view/View;)V", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "Lcom/kursx/smartbook/prefs/Preferences;", "i0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/server/Server;", "i", "Lcom/kursx/smartbook/server/Server;", "getServer", "()Lcom/kursx/smartbook/server/Server;", "setServer", "(Lcom/kursx/smartbook/server/Server;)V", C14330zk.f104882a, "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "j", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "l0", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/shared/PurchasesChecker;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/PurchasesChecker;", "k0", "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchaseChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchaseChecker", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "l", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "h0", "()Lcom/kursx/smartbook/shared/EncrDataImpl;", "setEncrData", "(Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "encrData", "Lcom/kursx/smartbook/server/api/Api;", "m", "Lcom/kursx/smartbook/server/api/Api;", "e0", "()Lcom/kursx/smartbook/server/api/Api;", "setApi", "(Lcom/kursx/smartbook/server/api/Api;)V", "api", "Lcom/kursx/smartbook/shared/Profile;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/Profile;", "j0", "()Lcom/kursx/smartbook/shared/Profile;", "setProfile", "(Lcom/kursx/smartbook/shared/Profile;)V", Scopes.PROFILE, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "o", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "d0", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/server/Backends;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/server/Backends;", "f0", "()Lcom/kursx/smartbook/server/Backends;", "setBackends", "(Lcom/kursx/smartbook/server/Backends;)V", "backends", "Lcom/kursx/smartbook/sharing/databinding/FragmentSharingBinding;", CampaignEx.JSON_KEY_AD_Q, "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "g0", "()Lcom/kursx/smartbook/sharing/databinding/FragmentSharingBinding;", "binding", "sharing_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class SharingFragment extends Hilt_SharingFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: r */
    static final /* synthetic */ KProperty[] f118477r = {Reflection.m151775j(new PropertyReference1Impl(SharingFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/sharing/databinding/FragmentSharingBinding;", 0))};

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Server server;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public PurchasesChecker purchaseChecker;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public EncrDataImpl encrData;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Api api;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Profile profile;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Backends backends;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: com.kursx.smartbook.sharing.SharingFragment$onViewCreated$2 */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.sharing.SharingFragment$onViewCreated$2", m151441f = "SharingFragment.kt", m151442l = {93, 100, InterfaceC13347c3.d.b.INSTANCE_DESTROYED}, m151443m = "invokeSuspend")
    static final class C157032 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f118540l;

        /* JADX INFO: renamed from: m */
        int f118541m;

        C157032(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SharingFragment.this.new C157032(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C157032) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:41:0x00c4 A[Catch: HttpException -> 0x0020, IOException -> 0x0023, TryCatch #2 {IOException -> 0x0023, HttpException -> 0x0020, blocks: (B:8:0x001b, B:51:0x014c, B:17:0x0032, B:39:0x00c0, B:41:0x00c4, B:42:0x00c8, B:44:0x010f, B:46:0x0115, B:47:0x0138, B:20:0x003b, B:34:0x0085, B:23:0x0042, B:25:0x0054, B:30:0x0060, B:35:0x0088), top: B:57:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:44:0x010f A[Catch: HttpException -> 0x0020, IOException -> 0x0023, TryCatch #2 {IOException -> 0x0023, HttpException -> 0x0020, blocks: (B:8:0x001b, B:51:0x014c, B:17:0x0032, B:39:0x00c0, B:41:0x00c4, B:42:0x00c8, B:44:0x010f, B:46:0x0115, B:47:0x0138, B:20:0x003b, B:34:0x0085, B:23:0x0042, B:25:0x0054, B:30:0x0060, B:35:0x0088), top: B:57:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:46:0x0115 A[Catch: HttpException -> 0x0020, IOException -> 0x0023, TryCatch #2 {IOException -> 0x0023, HttpException -> 0x0020, blocks: (B:8:0x001b, B:51:0x014c, B:17:0x0032, B:39:0x00c0, B:41:0x00c4, B:42:0x00c8, B:44:0x010f, B:46:0x0115, B:47:0x0138, B:20:0x003b, B:34:0x0085, B:23:0x0042, B:25:0x0054, B:30:0x0060, B:35:0x0088), top: B:57:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:49:0x0148 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:50:0x0149  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String path;
            Sharing sharing;
            Integer top;
            Object objM106039e;
            Sharing sharing2;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f118541m;
            try {
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    UserDto userDto = (UserDto) SharingFragment.this.m109061j0().getUser().getValue();
                    String sharing3 = userDto != null ? userDto.getSharing() : null;
                    if (sharing3 != null) {
                        SharingFragment.this.m109056d0().mo101014a("API_CALL", TuplesKt.m150704a("path", "sharing"));
                        Api apiM109057e0 = SharingFragment.this.m109057e0();
                        this.f118540l = sharing3;
                        this.f118541m = 1;
                        Object objM106199c = apiM109057e0.m106199c(sharing3, this);
                        if (objM106199c == objF) {
                            return objF;
                        }
                        path = sharing3;
                        obj = objM106199c;
                        sharing = (Sharing) obj;
                        if (path == null) {
                            path = sharing.getPath();
                        }
                        SharingFragment.this.m109054g0().f118561j.setText(SharingFragment.this.m109063l0().getUrl() + "/app/" + path);
                        SharingFragment.this.m109060i0().m104931C(SBKey.SHARING_URL.f112719c, "/app/" + path);
                        top = sharing.getTop();
                        if ((top != null ? top.intValue() : 0) > 0) {
                            CardView topCard = SharingFragment.this.m109054g0().f118562k;
                            Intrinsics.m151743i(topCard, "topCard");
                            ViewExtensionsKt.m108797r(topCard);
                            SharingFragment.this.m109054g0().f118558g.setText(String.valueOf(sharing.getTop()));
                        }
                        Backends backendsM109058f0 = SharingFragment.this.m109058f0();
                        this.f118540l = sharing;
                        this.f118541m = 3;
                        objM106039e = backendsM109058f0.m106039e(path, this);
                        if (objM106039e == objF) {
                            return objF;
                        }
                        sharing2 = sharing;
                        obj = objM106039e;
                    } else {
                        String string = Settings.Secure.getString(SharingFragment.this.requireContext().getContentResolver(), "android_id");
                        SharingFragment.this.m109056d0().mo101014a("API_CALL", TuplesKt.m150704a("path", "sharing"));
                        Api apiM109057e1 = SharingFragment.this.m109057e0();
                        Intrinsics.m151741g(string);
                        this.f118540l = sharing3;
                        this.f118541m = 2;
                        Object objM106213q = apiM109057e1.m106213q(string, this);
                        if (objM106213q == objF) {
                            return objF;
                        }
                        path = sharing3;
                        obj = objM106213q;
                        sharing = (Sharing) obj;
                        if (path == null) {
                            path = sharing.getPath();
                        }
                        SharingFragment.this.m109054g0().f118561j.setText(SharingFragment.this.m109063l0().getUrl() + "/app/" + path);
                        SharingFragment.this.m109060i0().m104931C(SBKey.SHARING_URL.f112719c, "/app/" + path);
                        top = sharing.getTop();
                        if ((top != null ? top.intValue() : 0) > 0) {
                            CardView topCard2 = SharingFragment.this.m109054g0().f118562k;
                            Intrinsics.m151743i(topCard2, "topCard");
                            ViewExtensionsKt.m108797r(topCard2);
                            SharingFragment.this.m109054g0().f118558g.setText(String.valueOf(sharing.getTop()));
                        }
                        Backends backendsM109058f1 = SharingFragment.this.m109058f0();
                        this.f118540l = sharing;
                        this.f118541m = 3;
                        objM106039e = backendsM109058f1.m106039e(path, this);
                        if (objM106039e == objF) {
                            return objF;
                        }
                        sharing2 = sharing;
                        obj = objM106039e;
                    }
                } else if (i3 == 1) {
                    path = (String) this.f118540l;
                    ResultKt.m150695b(obj);
                    sharing = (Sharing) obj;
                    if (path == null) {
                        path = sharing.getPath();
                    }
                    SharingFragment.this.m109054g0().f118561j.setText(SharingFragment.this.m109063l0().getUrl() + "/app/" + path);
                    SharingFragment.this.m109060i0().m104931C(SBKey.SHARING_URL.f112719c, "/app/" + path);
                    top = sharing.getTop();
                    if ((top != null ? top.intValue() : 0) > 0) {
                        CardView topCard3 = SharingFragment.this.m109054g0().f118562k;
                        Intrinsics.m151743i(topCard3, "topCard");
                        ViewExtensionsKt.m108797r(topCard3);
                        SharingFragment.this.m109054g0().f118558g.setText(String.valueOf(sharing.getTop()));
                    }
                    Backends backendsM109058f2 = SharingFragment.this.m109058f0();
                    this.f118540l = sharing;
                    this.f118541m = 3;
                    objM106039e = backendsM109058f2.m106039e(path, this);
                    if (objM106039e == objF) {
                        return objF;
                    }
                    sharing2 = sharing;
                    obj = objM106039e;
                } else if (i3 == 2) {
                    path = (String) this.f118540l;
                    ResultKt.m150695b(obj);
                    sharing = (Sharing) obj;
                    if (path == null) {
                        path = sharing.getPath();
                    }
                    SharingFragment.this.m109054g0().f118561j.setText(SharingFragment.this.m109063l0().getUrl() + "/app/" + path);
                    SharingFragment.this.m109060i0().m104931C(SBKey.SHARING_URL.f112719c, "/app/" + path);
                    top = sharing.getTop();
                    if ((top != null ? top.intValue() : 0) > 0) {
                        CardView topCard4 = SharingFragment.this.m109054g0().f118562k;
                        Intrinsics.m151743i(topCard4, "topCard");
                        ViewExtensionsKt.m108797r(topCard4);
                        SharingFragment.this.m109054g0().f118558g.setText(String.valueOf(sharing.getTop()));
                    }
                    Backends backendsM109058f3 = SharingFragment.this.m109058f0();
                    this.f118540l = sharing;
                    this.f118541m = 3;
                    objM106039e = backendsM109058f3.m106039e(path, this);
                    if (objM106039e == objF) {
                        return objF;
                    }
                    sharing2 = sharing;
                    obj = objM106039e;
                } else {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sharing2 = (Sharing) this.f118540l;
                    ResultKt.m150695b(obj);
                }
                SharingFragment.this.m109053c0(sharing2, ((Number) obj).intValue());
            } catch (IOException e3) {
                e3.printStackTrace();
            } catch (HttpException e4) {
                LoggerKt.m108356c(new SmartBookHttpException(e4, "sharing"), null, 2, null);
            }
            return Unit.f175455a;
        }
    }

    public SharingFragment() {
        super(R.layout.f118470a);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<SharingFragment, FragmentSharingBinding>() { // from class: com.kursx.smartbook.sharing.SharingFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentSharingBinding.m109106a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:120:0x0310  */
    /* JADX WARN: Code duplicated, block: B:137:0x0384  */
    /* JADX WARN: Code duplicated, block: B:152:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:165:0x0444  */
    /* JADX WARN: Code duplicated, block: B:181:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:196:0x050a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0105  */
    /* JADX WARN: Code duplicated, block: B:37:0x0118  */
    /* JADX WARN: Code duplicated, block: B:51:0x016a  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01da  */
    /* JADX WARN: Code duplicated, block: B:89:0x0248  */
    /* JADX INFO: renamed from: c0 */
    public final void m109053c0(Sharing sharing, int clicks) {
        String strValueOf;
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        String subscriptionEnd;
        String email;
        int iM104944e = m109060i0().m104944e(SBKey.SHARING_USED_COUNT.f112720c, 0);
        TextView downloadsCount = m109054g0().f118554c;
        Intrinsics.m151743i(downloadsCount, "downloadsCount");
        ViewExtensionsKt.m108797r(downloadsCount);
        if (iM104944e == 0) {
            strValueOf = String.valueOf(sharing.getCount());
        } else {
            strValueOf = sharing.getCount() + " (" + (sharing.getCount() - iM104944e) + ")";
        }
        m109054g0().f118554c.setText(getString(com.kursx.smartbook.shared.R.string.f117879u1, strValueOf, Integer.valueOf(clicks)));
        PurchasesChecker purchasesCheckerM109062k0 = m109062k0();
        Profile profile = purchasesCheckerM109062k0.getProfile();
        UserDto userDto = (UserDto) profile.getUser().getValue();
        if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
            zAfter = false;
        } else {
            try {
                zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
            } catch (NumberFormatException e3) {
                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                    email = "email";
                }
                LoggerKt.m108355b(e3, email);
                zAfter = false;
            }
        }
        if (zAfter) {
            z2 = true;
        } else {
            final Product product = Product.SUBSCRIPTION;
            final EncrDataImpl encrDataImplMo108403b = purchasesCheckerM109062k0.mo108403b();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$isPremium$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesCheckerM109062k0)).booleanValue()) {
                z2 = true;
            } else {
                final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b2 = purchasesCheckerM109062k0.mo108403b();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$isPremium$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM109062k0)).booleanValue()) {
                    z2 = true;
                } else {
                    final Product product3 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b3 = purchasesCheckerM109062k0.mo108403b();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$isPremium$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM109062k0)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl encrDataImplMo108403b4 = purchasesCheckerM109062k0.mo108403b();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$isPremium$4
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerM109062k0)).booleanValue()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                }
            }
        }
        if (z2) {
            z3 = true;
        } else {
            final Product product5 = Product.PREMIUM;
            Product product6 = Product.OFFLINE;
            if (product5 == product6 && purchasesCheckerM109062k0.mo108407f().m108431m()) {
                z13 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b5 = purchasesCheckerM109062k0.mo108403b();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$isPremium$5
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM109062k0)).booleanValue() || ((Boolean) purchasesCheckerM109062k0.mo108403b().m108259n(product5).invoke(purchasesCheckerM109062k0)).booleanValue()) {
                    z13 = true;
                } else {
                    final Profile profile2 = purchasesCheckerM109062k0.getProfile();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$isPremium$6
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            UserDto userDto3 = (UserDto) profile2.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product5.mo108386d()));
                        }
                    }.invoke(purchasesCheckerM109062k0)).booleanValue()) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                }
            }
            if (z13) {
                z3 = true;
            } else {
                final Product product7 = Product.REWORD_PREMIUM;
                if (product7 == product6 && purchasesCheckerM109062k0.mo108407f().m108431m()) {
                    z14 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b6 = purchasesCheckerM109062k0.mo108403b();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$isPremium$7
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product7.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM109062k0)).booleanValue() || ((Boolean) purchasesCheckerM109062k0.mo108403b().m108259n(product7).invoke(purchasesCheckerM109062k0)).booleanValue()) {
                        z14 = true;
                    } else {
                        final Profile profile3 = purchasesCheckerM109062k0.getProfile();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$isPremium$8
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product7.mo108386d()));
                            }
                        }.invoke(purchasesCheckerM109062k0)).booleanValue()) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    }
                }
                if (z14) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
        }
        if (z3) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        DirectionsController directionsController = DirectionsController.f114471a;
        if (directionsController.m106052b(m109060i0())) {
            PurchasesChecker purchasesCheckerM109062k1 = m109062k0();
            final Product product8 = Product.REVERSO;
            if (product8 == Product.OFFLINE && purchasesCheckerM109062k1.mo108407f().m108431m()) {
                z12 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b7 = purchasesCheckerM109062k1.mo108403b();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$hasAccess$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b7.getPreferences().m119168p(product8.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM109062k1)).booleanValue() || ((Boolean) purchasesCheckerM109062k1.mo108403b().m108259n(product8).invoke(purchasesCheckerM109062k1)).booleanValue()) {
                    z12 = true;
                } else {
                    final Profile profile4 = purchasesCheckerM109062k1.getProfile();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$hasAccess$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            UserDto userDto3 = (UserDto) profile4.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product8.mo108386d()));
                        }
                    }.invoke(purchasesCheckerM109062k1)).booleanValue()) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                }
            }
            if (!z12) {
                arrayList.add(new SharingItem(product8, com.kursx.smartbook.shared.R.string.f117618R5, com.kursx.smartbook.res.R.drawable.f114237R, 1));
            }
        }
        if (directionsController.m106051a(m109060i0())) {
            PurchasesChecker purchasesCheckerM109062k2 = m109062k0();
            final Product product9 = Product.OXFORD;
            if (product9 == Product.OFFLINE && purchasesCheckerM109062k2.mo108407f().m108431m()) {
                z11 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b8 = purchasesCheckerM109062k2.mo108403b();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$hasAccess$3
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b8.getPreferences().m119168p(product9.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM109062k2)).booleanValue() || ((Boolean) purchasesCheckerM109062k2.mo108403b().m108259n(product9).invoke(purchasesCheckerM109062k2)).booleanValue()) {
                    z11 = true;
                } else {
                    final Profile profile5 = purchasesCheckerM109062k2.getProfile();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$hasAccess$4
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            UserDto userDto3 = (UserDto) profile5.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product9.mo108386d()));
                        }
                    }.invoke(purchasesCheckerM109062k2)).booleanValue()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                }
            }
            if (!z11) {
                arrayList.add(new SharingItem(product9, com.kursx.smartbook.shared.R.string.f117719c5, com.kursx.smartbook.res.R.drawable.f114236Q, 3));
            }
        }
        PurchasesChecker purchasesCheckerM109062k3 = m109062k0();
        final Product product10 = Product.RECOMMENDATIONS;
        final Product product11 = Product.OFFLINE;
        if (product10 == product11 && purchasesCheckerM109062k3.mo108407f().m108431m()) {
            z4 = true;
        } else {
            final EncrDataImpl encrDataImplMo108403b9 = purchasesCheckerM109062k3.mo108403b();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$hasAccess$5
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b9.getPreferences().m119168p(product10.mo108387e(), false));
                }
            }.invoke(purchasesCheckerM109062k3)).booleanValue() || ((Boolean) purchasesCheckerM109062k3.mo108403b().m108259n(product10).invoke(purchasesCheckerM109062k3)).booleanValue()) {
                z4 = true;
            } else {
                final Profile profile6 = purchasesCheckerM109062k3.getProfile();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$hasAccess$6
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        String purchases;
                        List listO0;
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        UserDto userDto3 = (UserDto) profile6.getUser().getValue();
                        return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product10.mo108386d()));
                    }
                }.invoke(purchasesCheckerM109062k3)).booleanValue()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
        }
        if (!z4) {
            arrayList.add(new SharingItem(product10, com.kursx.smartbook.shared.R.string.f117664W6, com.kursx.smartbook.res.R.drawable.f114224E, 5));
        }
        PurchasesChecker purchasesCheckerM109062k4 = m109062k0();
        final Product product12 = Product.WORDS_STATISTICS;
        if (product12 == product11 && purchasesCheckerM109062k4.mo108407f().m108431m()) {
            z5 = true;
        } else {
            final EncrDataImpl encrDataImplMo108403b10 = purchasesCheckerM109062k4.mo108403b();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$hasAccess$7
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b10.getPreferences().m119168p(product12.mo108387e(), false));
                }
            }.invoke(purchasesCheckerM109062k4)).booleanValue() || ((Boolean) purchasesCheckerM109062k4.mo108403b().m108259n(product12).invoke(purchasesCheckerM109062k4)).booleanValue()) {
                z5 = true;
            } else {
                final Profile profile7 = purchasesCheckerM109062k4.getProfile();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$hasAccess$8
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        String purchases;
                        List listO0;
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        UserDto userDto3 = (UserDto) profile7.getUser().getValue();
                        return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product12.mo108386d()));
                    }
                }.invoke(purchasesCheckerM109062k4)).booleanValue()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
        }
        if (!z5) {
            arrayList.add(new SharingItem(product12, com.kursx.smartbook.shared.R.string.f117682Y6, com.kursx.smartbook.res.R.drawable.f114256p, 5));
        }
        if (Intrinsics.m151739e(m109060i0().m104959v(), "ru")) {
            PurchasesChecker purchasesCheckerM109062k5 = m109062k0();
            final Product product13 = Product.PREMIUM_BOOKS;
            if (product13 == product11 && purchasesCheckerM109062k5.mo108407f().m108431m()) {
                z10 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b11 = purchasesCheckerM109062k5.mo108403b();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$hasAccess$9
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b11.getPreferences().m119168p(product13.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM109062k5)).booleanValue() || ((Boolean) purchasesCheckerM109062k5.mo108403b().m108259n(product13).invoke(purchasesCheckerM109062k5)).booleanValue()) {
                    z10 = true;
                } else {
                    final Profile profile8 = purchasesCheckerM109062k5.getProfile();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$hasAccess$10
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            UserDto userDto3 = (UserDto) profile8.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product13.mo108386d()));
                        }
                    }.invoke(purchasesCheckerM109062k5)).booleanValue()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
            }
            if (!z10) {
                arrayList.add(new SharingItem(product13, com.kursx.smartbook.shared.R.string.f117628S6, com.kursx.smartbook.res.R.drawable.f114222C, 10));
            }
        }
        PurchasesChecker purchasesCheckerM109062k6 = m109062k0();
        final Product product14 = Product.ADS;
        if (product14 == product11 && purchasesCheckerM109062k6.mo108407f().m108431m()) {
            z6 = true;
        } else {
            final EncrDataImpl encrDataImplMo108403b12 = purchasesCheckerM109062k6.mo108403b();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$hasAccess$11
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b12.getPreferences().m119168p(product14.mo108387e(), false));
                }
            }.invoke(purchasesCheckerM109062k6)).booleanValue() || ((Boolean) purchasesCheckerM109062k6.mo108403b().m108259n(product14).invoke(purchasesCheckerM109062k6)).booleanValue()) {
                z6 = true;
            } else {
                final Profile profile9 = purchasesCheckerM109062k6.getProfile();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$hasAccess$12
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        String purchases;
                        List listO0;
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        UserDto userDto3 = (UserDto) profile9.getUser().getValue();
                        return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product14.mo108386d()));
                    }
                }.invoke(purchasesCheckerM109062k6)).booleanValue()) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
        }
        if (!z6) {
            arrayList.add(new SharingItem(product14, com.kursx.smartbook.shared.R.string.f117619R6, com.kursx.smartbook.res.R.drawable.f114251k, 10));
        }
        PurchasesChecker purchasesCheckerM109062k7 = m109062k0();
        if (purchasesCheckerM109062k7.mo108407f().m108431m()) {
            z7 = true;
        } else {
            final EncrDataImpl encrDataImplMo108403b13 = purchasesCheckerM109062k7.mo108403b();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$hasAccess$13
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b13.getPreferences().m119168p(product11.mo108387e(), false));
                }
            }.invoke(purchasesCheckerM109062k7)).booleanValue() || ((Boolean) purchasesCheckerM109062k7.mo108403b().m108259n(product11).invoke(purchasesCheckerM109062k7)).booleanValue()) {
                z7 = true;
            } else {
                final Profile profile10 = purchasesCheckerM109062k7.getProfile();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$hasAccess$14
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        String purchases;
                        List listO0;
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        UserDto userDto3 = (UserDto) profile10.getUser().getValue();
                        return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product11.mo108386d()));
                    }
                }.invoke(purchasesCheckerM109062k7)).booleanValue()) {
                    z7 = true;
                } else {
                    z7 = false;
                }
            }
        }
        if (!z7) {
            arrayList.add(new SharingItem(product11, com.kursx.smartbook.shared.R.string.f117655V6, com.kursx.smartbook.res.R.drawable.f114263w, 15));
        }
        PurchasesChecker purchasesCheckerM109062k8 = m109062k0();
        final Product product15 = Product.EXPORT;
        if (product15 == product11 && purchasesCheckerM109062k8.mo108407f().m108431m()) {
            z8 = true;
        } else {
            final EncrDataImpl encrDataImplMo108403b14 = purchasesCheckerM109062k8.mo108403b();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$hasAccess$15
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b14.getPreferences().m119168p(product15.mo108387e(), false));
                }
            }.invoke(purchasesCheckerM109062k8)).booleanValue() || ((Boolean) purchasesCheckerM109062k8.mo108403b().m108259n(product15).invoke(purchasesCheckerM109062k8)).booleanValue()) {
                z8 = true;
            } else {
                final Profile profile11 = purchasesCheckerM109062k8.getProfile();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$hasAccess$16
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        String purchases;
                        List listO0;
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        UserDto userDto3 = (UserDto) profile11.getUser().getValue();
                        return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product15.mo108386d()));
                    }
                }.invoke(purchasesCheckerM109062k8)).booleanValue()) {
                    z8 = true;
                } else {
                    z8 = false;
                }
            }
        }
        if (!z8) {
            arrayList.add(new SharingItem(product15, com.kursx.smartbook.shared.R.string.f117637T6, com.kursx.smartbook.res.R.drawable.f114252l, 15));
        }
        PurchasesChecker purchasesCheckerM109062k9 = m109062k0();
        final Product product16 = Product.TRANSLATION;
        if (product16 != product11 || !purchasesCheckerM109062k9.mo108407f().m108431m()) {
            final EncrDataImpl encrDataImplMo108403b15 = purchasesCheckerM109062k9.mo108403b();
            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$hasAccess$17
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b15.getPreferences().m119168p(product16.mo108387e(), false));
                }
            }.invoke(purchasesCheckerM109062k9)).booleanValue() && !((Boolean) purchasesCheckerM109062k9.mo108403b().m108259n(product16).invoke(purchasesCheckerM109062k9)).booleanValue()) {
                final Profile profile12 = purchasesCheckerM109062k9.getProfile();
                z9 = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.sharing.SharingFragment$drawSharing$$inlined$hasAccess$18
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        String purchases;
                        List listO0;
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        UserDto userDto3 = (UserDto) profile12.getUser().getValue();
                        return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product16.mo108386d()));
                    }
                }.invoke(purchasesCheckerM109062k9)).booleanValue();
            }
        }
        if (!z9) {
            arrayList.add(new SharingItem(product16, com.kursx.smartbook.shared.R.string.f117673X6, com.kursx.smartbook.res.R.drawable.f114255o, 20));
        }
        m109054g0().f118555d.setAdapter(new SharingAdapter(arrayList, m109060i0(), sharing, m109059h0(), m109056d0()));
        if (arrayList.size() < 4) {
            m109054g0().f118555d.setLayoutManager(new LinearLayoutManager(requireContext()));
        } else {
            m109054g0().f118555d.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public final FragmentSharingBinding m109054g0() {
        return (FragmentSharingBinding) this.binding.getValue(this, f118477r[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static final void m109055m0(SharingFragment sharingFragment, View view) {
        sharingFragment.dismiss();
    }

    /* JADX INFO: renamed from: d0 */
    public final AnalyticsImpl m109056d0() {
        AnalyticsImpl analyticsImpl = this.analytics;
        if (analyticsImpl != null) {
            return analyticsImpl;
        }
        Intrinsics.m151734B("analytics");
        return null;
    }

    /* JADX INFO: renamed from: e0 */
    public final Api m109057e0() {
        Api api = this.api;
        if (api != null) {
            return api;
        }
        Intrinsics.m151734B("api");
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public final Backends m109058f0() {
        Backends backends = this.backends;
        if (backends != null) {
            return backends;
        }
        Intrinsics.m151734B("backends");
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    public final EncrDataImpl m109059h0() {
        EncrDataImpl encrDataImpl = this.encrData;
        if (encrDataImpl != null) {
            return encrDataImpl;
        }
        Intrinsics.m151734B("encrData");
        return null;
    }

    /* JADX INFO: renamed from: i0 */
    public final Preferences m109060i0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: j0 */
    public final Profile m109061j0() {
        Profile profile = this.profile;
        if (profile != null) {
            return profile;
        }
        Intrinsics.m151734B(Scopes.PROFILE);
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public final PurchasesChecker m109062k0() {
        PurchasesChecker purchasesChecker = this.purchaseChecker;
        if (purchasesChecker != null) {
            return purchasesChecker;
        }
        Intrinsics.m151734B("purchaseChecker");
        return null;
    }

    /* JADX INFO: renamed from: l0 */
    public final FirebaseRemoteConfig m109063l0() {
        FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
        if (firebaseRemoteConfig != null) {
            return firebaseRemoteConfig;
        }
        Intrinsics.m151734B("remoteConfig");
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v2) {
        Util util = Util.f118038a;
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        TextView sharingUrl = m109054g0().f118561j;
        Intrinsics.m151743i(sharingUrl, "sharingUrl");
        util.m108588c(contextRequireContext, ViewExtensionsKt.m108775H(sharingUrl));
        Toast.makeText(requireContext(), com.kursx.smartbook.shared.R.string.f117797l0, 0).show();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        m109054g0().f118553b.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.sharing.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SharingFragment.m109055m0(this.f118551b, view2);
            }
        });
        m109054g0().f118557f.setOnClickListener(this);
        m109054g0().f118561j.setOnClickListener(this);
        String strM104927l = Preferences.m104927l(m109060i0(), SBKey.SHARING_URL.f112719c, null, 2, null);
        if (!Intrinsics.m151739e(strM104927l, "")) {
            m109054g0().f118561j.setText(m109063l0().getUrl() + strM104927l);
        }
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new C157032(null), 3, null);
    }
}
