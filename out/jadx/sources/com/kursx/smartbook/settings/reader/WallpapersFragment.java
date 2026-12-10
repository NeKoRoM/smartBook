package com.kursx.smartbook.settings.reader;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FileChooserContract;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.shared.SBResources;
import com.kursx.smartbook.shared.UserBackgroundDrawer;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J!\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00107\u001a\u0002008\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010<\u001a\u0010\u0012\f\u0012\n 9*\u0004\u0018\u00010\u00050\u0005088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006="}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/WallpapersFragment;", "Landroidx/fragment/app/Fragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "c0", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "v", "onClick", "(Landroid/view/View;)V", "Lcom/kursx/smartbook/common/files/FilesManager;", "h", "Lcom/kursx/smartbook/common/files/FilesManager;", "Y", "()Lcom/kursx/smartbook/common/files/FilesManager;", "setFilesManager", "(Lcom/kursx/smartbook/common/files/FilesManager;)V", "filesManager", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "i", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "getDirectoriesManager", "()Lcom/kursx/smartbook/common/files/DirectoriesManager;", "setDirectoriesManager", "(Lcom/kursx/smartbook/common/files/DirectoriesManager;)V", "directoriesManager", "Lcom/kursx/smartbook/prefs/Preferences;", "j", "Lcom/kursx/smartbook/prefs/Preferences;", "Z", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/preferences/Colors;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/preferences/Colors;", "X", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Landroid/widget/ImageView;", "l", "Landroid/widget/ImageView;", "a0", "()Landroid/widget/ImageView;", "b0", "(Landroid/widget/ImageView;)V", "usersWallpaper", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "m", "Landroidx/activity/result/ActivityResultLauncher;", "backgroundChooser", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
public final class WallpapersFragment extends Hilt_WallpapersFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public FilesManager filesManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public ImageView usersWallpaper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ActivityResultLauncher backgroundChooser;

    public WallpapersFragment() {
        super(R.layout.f115435v);
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new FileChooserContract("image/*"), new ActivityResultCallback() { // from class: com.kursx.smartbook.settings.reader.t
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                WallpapersFragment.m107573W(this.f116616b, (Uri) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.backgroundChooser = activityResultLauncherRegisterForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final void m107573W(WallpapersFragment wallpapersFragment, Uri uri) {
        if (uri != null) {
            LifecycleOwner viewLifecycleOwner = wallpapersFragment.getViewLifecycleOwner();
            Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), Dispatchers.m158454b(), null, new WallpapersFragment$backgroundChooser$1$1(uri, wallpapersFragment, null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public final void m107574c0() {
        try {
            ImageView imageViewM107578a0 = m107578a0();
            FilesManager filesManagerM107576Y = m107576Y();
            Context contextRequireContext = requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            imageViewM107578a0.setBackground(Drawable.createFromPath(filesManagerM107576Y.m101110e(contextRequireContext).getAbsolutePath()));
        } catch (OutOfMemoryError e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: X */
    public final Colors m107575X() {
        Colors colors = this.colors;
        if (colors != null) {
            return colors;
        }
        Intrinsics.m151734B("colors");
        return null;
    }

    /* JADX INFO: renamed from: Y */
    public final FilesManager m107576Y() {
        FilesManager filesManager = this.filesManager;
        if (filesManager != null) {
            return filesManager;
        }
        Intrinsics.m151734B("filesManager");
        return null;
    }

    /* JADX INFO: renamed from: Z */
    public final Preferences m107577Z() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: a0 */
    public final ImageView m107578a0() {
        ImageView imageView = this.usersWallpaper;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.m151734B("usersWallpaper");
        return null;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m107579b0(ImageView imageView) {
        Intrinsics.m151744j(imageView, "<set-?>");
        this.usersWallpaper = imageView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v2) {
        Intrinsics.m151744j(v2, "v");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.kursx.smartbook.settings.reader.InterfaceSettingsActivity");
        RecyclerView recyclerView = ((InterfaceSettingsActivity) fragmentActivityRequireActivity).m107487L0().f116017e;
        Intrinsics.m151743i(recyclerView, "recyclerView");
        int id = v2.getId();
        if (id == R.id.f115403z0) {
            Preferences preferencesM107577Z = m107577Z();
            SBResources sBResources = SBResources.f117956a;
            Resources resources = getResources();
            Intrinsics.m151743i(resources, "getResources(...)");
            preferencesM107577Z.m104929A(sBResources.m108448i(resources) ? SBKey.NIGHT_BCG.f112620c : SBKey.BCG.f112576c, R.mipmap.f115443d);
        } else if (id == R.id.f115289A0) {
            Preferences preferencesM107577Z2 = m107577Z();
            SBResources sBResources2 = SBResources.f117956a;
            Resources resources2 = getResources();
            Intrinsics.m151743i(resources2, "getResources(...)");
            preferencesM107577Z2.m104929A(sBResources2.m108448i(resources2) ? SBKey.NIGHT_BCG.f112620c : SBKey.BCG.f112576c, R.mipmap.f115444e);
        } else if (id == R.id.f115291B0) {
            Preferences preferencesM107577Z3 = m107577Z();
            SBResources sBResources3 = SBResources.f117956a;
            Resources resources3 = getResources();
            Intrinsics.m151743i(resources3, "getResources(...)");
            preferencesM107577Z3.m104929A(sBResources3.m108448i(resources3) ? SBKey.NIGHT_BCG.f112620c : SBKey.BCG.f112576c, R.mipmap.f115445f);
        } else if (id == R.id.f115307J0) {
            Preferences preferencesM107577Z4 = m107577Z();
            SBResources sBResources4 = SBResources.f117956a;
            Resources resources4 = getResources();
            Intrinsics.m151743i(resources4, "getResources(...)");
            preferencesM107577Z4.m104929A(sBResources4.m108448i(resources4) ? SBKey.NIGHT_BCG.f112620c : SBKey.BCG.f112576c, R.mipmap.f115442c);
        } else if (id == R.id.f115297E0) {
            Preferences preferencesM107577Z5 = m107577Z();
            SBResources sBResources5 = SBResources.f117956a;
            Resources resources5 = getResources();
            Intrinsics.m151743i(resources5, "getResources(...)");
            preferencesM107577Z5.m104929A(sBResources5.m108448i(resources5) ? SBKey.NIGHT_BCG.f112620c : SBKey.BCG.f112576c, R.mipmap.f115448i);
        } else if (id == R.id.f115305I0) {
            Preferences preferencesM107577Z6 = m107577Z();
            SBResources sBResources6 = SBResources.f117956a;
            Resources resources6 = getResources();
            Intrinsics.m151743i(resources6, "getResources(...)");
            preferencesM107577Z6.m104929A(sBResources6.m108448i(resources6) ? SBKey.NIGHT_BCG.f112620c : SBKey.BCG.f112576c, R.mipmap.f115446g);
        } else if (id == R.id.f115293C0) {
            Preferences preferencesM107577Z7 = m107577Z();
            SBResources sBResources7 = SBResources.f117956a;
            Resources resources7 = getResources();
            Intrinsics.m151743i(resources7, "getResources(...)");
            preferencesM107577Z7.m104929A(sBResources7.m108448i(resources7) ? SBKey.NIGHT_BCG.f112620c : SBKey.BCG.f112576c, R.mipmap.f115440a);
        } else if (id == R.id.f115301G0) {
            Preferences preferencesM107577Z8 = m107577Z();
            SBResources sBResources8 = SBResources.f117956a;
            Resources resources8 = getResources();
            Intrinsics.m151743i(resources8, "getResources(...)");
            preferencesM107577Z8.m104929A(sBResources8.m108448i(resources8) ? SBKey.NIGHT_BCG.f112620c : SBKey.BCG.f112576c, R.mipmap.f115447h);
        } else if (id == R.id.f115303H0) {
            FilesManager filesManagerM107576Y = m107576Y();
            Context contextRequireContext = requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            if (filesManagerM107576Y.m101110e(contextRequireContext).exists()) {
                Preferences preferencesM107577Z9 = m107577Z();
                SBResources sBResources9 = SBResources.f117956a;
                Resources resources9 = getResources();
                Intrinsics.m151743i(resources9, "getResources(...)");
                preferencesM107577Z9.m104932D(sBResources9.m108448i(resources9) ? SBKey.NIGHT_IMAGE_BCG.f112626c : SBKey.IMAGE_BCG.f112605c, true);
                Preferences preferencesM107577Z10 = m107577Z();
                Resources resources10 = getResources();
                Intrinsics.m151743i(resources10, "getResources(...)");
                preferencesM107577Z10.m104929A(sBResources9.m108448i(resources10) ? SBKey.NIGHT_BCG.f112620c : SBKey.BCG.f112576c, 0);
                UserBackgroundDrawer.f118037a.m108581b(recyclerView, m107576Y(), m107577Z(), m107575X());
                return;
            }
        } else if (id == R.id.f115295D0) {
            this.backgroundChooser.m420a(Unit.f175455a);
        } else if (id == R.id.f115299F0) {
            Preferences preferencesM107577Z11 = m107577Z();
            SBResources sBResources10 = SBResources.f117956a;
            Resources resources11 = getResources();
            Intrinsics.m151743i(resources11, "getResources(...)");
            preferencesM107577Z11.m104929A(sBResources10.m108448i(resources11) ? SBKey.NIGHT_BCG.f112620c : SBKey.BCG.f112576c, 0);
            FilesManager filesManagerM107576Y2 = m107576Y();
            Context contextRequireContext2 = requireContext();
            Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
            filesManagerM107576Y2.m101110e(contextRequireContext2).delete();
        }
        Preferences preferencesM107577Z12 = m107577Z();
        SBResources sBResources11 = SBResources.f117956a;
        Resources resources12 = getResources();
        Intrinsics.m151743i(resources12, "getResources(...)");
        preferencesM107577Z12.m104932D(sBResources11.m108448i(resources12) ? SBKey.NIGHT_IMAGE_BCG.f112626c : SBKey.IMAGE_BCG.f112605c, false);
        UserBackgroundDrawer.f118037a.m108581b(recyclerView, m107576Y(), m107577Z(), m107575X());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        m107579b0((ImageView) view.findViewById(R.id.f115303H0));
        int[] iArr = {R.id.f115403z0, R.id.f115289A0, R.id.f115291B0, R.id.f115307J0, R.id.f115297E0, R.id.f115305I0, R.id.f115293C0, R.id.f115301G0, R.id.f115303H0, R.id.f115295D0, R.id.f115299F0};
        for (int i3 = 0; i3 < 11; i3++) {
            ViewExtensionsKt.m108791l(view, iArr[i3]).setOnClickListener(this);
        }
        FilesManager filesManagerM107576Y = m107576Y();
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        if (filesManagerM107576Y.m101110e(contextRequireContext).exists()) {
            m107574c0();
        }
    }
}
