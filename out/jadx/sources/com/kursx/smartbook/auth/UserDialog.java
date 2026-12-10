package com.kursx.smartbook.auth;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.LifecycleOwnerKt;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.customview.DialogCustomViewExtKt;
import com.google.android.gms.common.Scopes;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.interfaces.RefreshUserUseCase;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/auth/UserDialog;", "", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "Lcom/kursx/smartbook/shared/interfaces/RefreshUserUseCase;", "refreshUserUseCase", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "<init>", "(Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/Profile;Lcom/kursx/smartbook/shared/interfaces/RefreshUserUseCase;Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lkotlin/Function0;", "", "onClickSignOut", "c", "(Landroidx/fragment/app/FragmentActivity;Lkotlin/jvm/functions/Function0;)V", "a", "Lcom/kursx/smartbook/shared/routing/Router;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/shared/Profile;", "Lcom/kursx/smartbook/shared/interfaces/RefreshUserUseCase;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/PurchasesChecker;", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class UserDialog {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Profile profile;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final RefreshUserUseCase refreshUserUseCase;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    public UserDialog(Router router, Profile profile, RefreshUserUseCase refreshUserUseCase, PurchasesChecker purchasesChecker) {
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(profile, "profile");
        Intrinsics.m151744j(refreshUserUseCase, "refreshUserUseCase");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        this.router = router;
        this.profile = profile;
        this.refreshUserUseCase = refreshUserUseCase;
        this.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m100145d(UserDialog userDialog, FragmentActivity fragmentActivity, Function0 function0, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            function0 = null;
        }
        userDialog.m100147c(fragmentActivity, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Unit m100146e(FragmentActivity fragmentActivity, UserDialog userDialog, Function0 function0, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        GoogleAuth.f105764a.m100133c(fragmentActivity);
        userDialog.profile.m108395b();
        Intrinsics.m151741g(function0);
        function0.invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: c */
    public final void m100147c(final FragmentActivity activity, final Function0 onClickSignOut) {
        Intrinsics.m151744j(activity, "activity");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(activity), null, null, new UserDialog$show$1(this, null), 3, null);
        UserDto userDto = (UserDto) this.profile.getUser().getValue();
        if (userDto != null) {
            View viewInflate = View.inflate(activity, R.layout.f105812d, null);
            ((TextView) viewInflate.findViewById(R.id.f105781A)).setText(UserDialogKt.m100149b(userDto, activity));
            String email = userDto.getEmail();
            if (Intrinsics.m151739e(userDto.getConfirmed(), Boolean.FALSE) && email != null) {
                Router.DefaultImpls.m108935d(this.router, Router.BottomSheet.EmailConfirmation.f118296a, null, 2, null);
                return;
            }
            MaterialDialog materialDialogM43403v = MaterialDialog.m43403v(DialogCustomViewExtKt.m43438b(DialogBuilder.f117290a.m108233d(activity), null, viewInflate, false, false, false, false, 57, null), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117724d0), null, null, 6, null);
            if (onClickSignOut != null) {
                materialDialogM43403v = MaterialDialog.m43401q(materialDialogM43403v, Integer.valueOf(com.kursx.smartbook.shared.R.string.f117918y4), null, new Function1() { // from class: com.kursx.smartbook.auth.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UserDialog.m100146e(activity, this, onClickSignOut, (MaterialDialog) obj);
                    }
                }, 2, null);
            }
            materialDialogM43403v.show();
        }
    }
}
