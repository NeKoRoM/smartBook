package com.kursx.smartbook.store;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.BundleExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.interfaces.DeviceIds;
import com.kursx.smartbook.shared.view.RoundedCornerLayout;
import com.kursx.smartbook.store.databinding.FragmentStoreVideoBinding;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.File;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 12\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00063"}, m150671d2 = {"Lcom/kursx/smartbook/store/StoreVideoFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/store/databinding/FragmentStoreVideoBinding;", "h", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "d0", "()Lcom/kursx/smartbook/store/databinding/FragmentStoreVideoBinding;", "binding", "Lcom/kursx/smartbook/shared/interfaces/DeviceIds;", "i", "Lcom/kursx/smartbook/shared/interfaces/DeviceIds;", "e0", "()Lcom/kursx/smartbook/shared/interfaces/DeviceIds;", "setDeviceIds", "(Lcom/kursx/smartbook/shared/interfaces/DeviceIds;)V", "deviceIds", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "j", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "f0", "()Lcom/kursx/smartbook/common/files/DirectoriesManager;", "setDirectoriesManager", "(Lcom/kursx/smartbook/common/files/DirectoriesManager;)V", "directoriesManager", "Lcom/kursx/smartbook/server/Backends;", "l", "Lcom/kursx/smartbook/server/Backends;", "c0", "()Lcom/kursx/smartbook/server/Backends;", "setBackends", "(Lcom/kursx/smartbook/server/Backends;)V", "backends", "m", "Companion", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class StoreVideoFragment extends Hilt_StoreVideoFragment {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public DeviceIds deviceIds;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Backends backends;

    /* JADX INFO: renamed from: n */
    static final /* synthetic */ KProperty[] f119301n = {Reflection.m151775j(new PropertyReference1Impl(StoreVideoFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/store/databinding/FragmentStoreVideoBinding;", 0))};

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/store/StoreVideoFragment$Companion;", "", "<init>", "()V", "", "title", "description", "video", "Lcom/kursx/smartbook/store/StoreVideoFragment;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/kursx/smartbook/store/StoreVideoFragment;", "TITLE", "Ljava/lang/String;", "DESCRIPTION", "VIDEO", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final StoreVideoFragment m109532a(String title, String description, String video) {
            Intrinsics.m151744j(title, "title");
            Intrinsics.m151744j(description, "description");
            Intrinsics.m151744j(video, "video");
            StoreVideoFragment storeVideoFragment = new StoreVideoFragment();
            storeVideoFragment.setArguments(BundleKt.m27422b(TuplesKt.m150704a("TITLE", title), TuplesKt.m150704a("DESCRIPTION", description), TuplesKt.m150704a("VIDEO", video)));
            return storeVideoFragment;
        }
    }

    public StoreVideoFragment() {
        super(R.layout.f119067b);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<StoreVideoFragment, FragmentStoreVideoBinding>() { // from class: com.kursx.smartbook.store.StoreVideoFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentStoreVideoBinding.m109551a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
    }

    /* JADX INFO: renamed from: d0 */
    private final FragmentStoreVideoBinding m109525d0() {
        return (FragmentStoreVideoBinding) this.binding.getValue(this, f119301n[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public static final void m109526g0(StoreVideoFragment storeVideoFragment, View view) {
        storeVideoFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public static final boolean m109527h0(File file, StoreVideoFragment storeVideoFragment, Uri uri, MediaPlayer mediaPlayer, int i3, int i4) {
        file.delete();
        if (!ArraysKt.m150978h0(new String[]{"reverso.mp4", "translators.mp4", "oxford.mov"}, file.getName()) && i4 != Integer.MIN_VALUE && !Intrinsics.m151739e(storeVideoFragment.m109530e0().mo102981e(), "c710758ecd5da349bcddd6a5fd7f962c")) {
            LoggerKt.m108356c(new IllegalStateException(file.getName() + " " + i3 + " " + i4), null, 2, null);
        }
        ImageView frame = storeVideoFragment.m109525d0().f119354e;
        Intrinsics.m151743i(frame, "frame");
        ViewExtensionsKt.m108796q(frame);
        RoundedCornerLayout layout = storeVideoFragment.m109525d0().f119355f;
        Intrinsics.m151743i(layout, "layout");
        ViewExtensionsKt.m108796q(layout);
        ProgressBar progress = storeVideoFragment.m109525d0().f119356g;
        Intrinsics.m151743i(progress, "progress");
        ViewExtensionsKt.m108797r(progress);
        storeVideoFragment.m109525d0().f119358i.setVideoURI(uri);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final void m109528i0(StoreVideoFragment storeVideoFragment, MediaPlayer mediaPlayer) {
        RoundedCornerLayout layout = storeVideoFragment.m109525d0().f119355f;
        Intrinsics.m151743i(layout, "layout");
        ViewExtensionsKt.m108797r(layout);
        ImageView frame = storeVideoFragment.m109525d0().f119354e;
        Intrinsics.m151743i(frame, "frame");
        ViewExtensionsKt.m108797r(frame);
        ProgressBar progress = storeVideoFragment.m109525d0().f119356g;
        Intrinsics.m151743i(progress, "progress");
        ViewExtensionsKt.m108795p(progress);
        mediaPlayer.setLooping(true);
        mediaPlayer.start();
    }

    /* JADX INFO: renamed from: c0 */
    public final Backends m109529c0() {
        Backends backends = this.backends;
        if (backends != null) {
            return backends;
        }
        Intrinsics.m151734B("backends");
        return null;
    }

    /* JADX INFO: renamed from: e0 */
    public final DeviceIds m109530e0() {
        DeviceIds deviceIds = this.deviceIds;
        if (deviceIds != null) {
            return deviceIds;
        }
        Intrinsics.m151734B("deviceIds");
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public final DirectoriesManager m109531f0() {
        DirectoriesManager directoriesManager = this.directoriesManager;
        if (directoriesManager != null) {
            return directoriesManager;
        }
        Intrinsics.m151734B("directoriesManager");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        Bundle bundleRequireArguments = requireArguments();
        Intrinsics.m151743i(bundleRequireArguments, "requireArguments(...)");
        String strM108713b = BundleExtensionsKt.m108713b(bundleRequireArguments, "TITLE");
        Bundle bundleRequireArguments2 = requireArguments();
        Intrinsics.m151743i(bundleRequireArguments2, "requireArguments(...)");
        String strM108713b2 = BundleExtensionsKt.m108713b(bundleRequireArguments2, "DESCRIPTION");
        Bundle bundleRequireArguments3 = requireArguments();
        Intrinsics.m151743i(bundleRequireArguments3, "requireArguments(...)");
        String strM108713b3 = BundleExtensionsKt.m108713b(bundleRequireArguments3, "VIDEO");
        m109525d0().f119352c.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.store.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StoreVideoFragment.m109526g0(this.f119399b, view2);
            }
        });
        ViewGroup.LayoutParams layoutParams = m109525d0().f119358i.getLayoutParams();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
        layoutParams.height = (int) (((double) ActivityExtensionsKt.m108702i(fragmentActivityRequireActivity).height()) * 0.65d);
        view.setBackgroundResource(R.drawable.f119035d);
        m109525d0().f119356g.getIndeterminateDrawable().setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        m109525d0().f119357h.setText(strM108713b);
        m109525d0().f119353d.setText(strM108713b2);
        final File file = new File(m109531f0().getVideosDir(), strM108713b3);
        final Uri uri = Uri.parse(m109529c0().m106045n() + "/file/" + strM108713b3);
        m109525d0().f119358i.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.kursx.smartbook.store.i0
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i3, int i4) {
                return StoreVideoFragment.m109527h0(file, this, uri, mediaPlayer, i3, i4);
            }
        });
        if (!file.exists() || file.length() <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            m109525d0().f119358i.setVideoURI(uri);
        } else {
            m109525d0().f119358i.setVideoPath(file.getAbsolutePath());
        }
        m109525d0().f119358i.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.kursx.smartbook.store.j0
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                StoreVideoFragment.m109528i0(this.f119416b, mediaPlayer);
            }
        });
    }
}
