package com.kursx.smartbook.shared;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import com.google.android.gms.drive.DriveFile;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/shared/Email;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "", "body", "", "a", "(Landroid/content/Context;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/shared/PurchasesChecker;Ljava/lang/String;)V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Email {

    /* JADX INFO: renamed from: a */
    public static final Email f117299a = new Email();

    private Email() {
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m108243b(Email email, Context context, FirebaseRemoteConfig firebaseRemoteConfig, PurchasesChecker purchasesChecker, String str, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            str = null;
        }
        email.m108244a(context, firebaseRemoteConfig, purchasesChecker, str);
    }

    /* JADX WARN: Code duplicated, block: B:139:0x031e  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:43:0x011a  */
    /* JADX WARN: Code duplicated, block: B:45:0x011d  */
    /* JADX WARN: Code duplicated, block: B:46:0x011f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0125  */
    /* JADX INFO: renamed from: a */
    public final void m108244a(Context context, FirebaseRemoteConfig remoteConfig, PurchasesChecker purchasesChecker, String body) {
        ResolveInfo next;
        boolean z2;
        boolean zAfter;
        boolean zAfter2;
        boolean z3;
        String str;
        String subscriptionEnd;
        String email;
        String subscriptionEnd2;
        String email2;
        UserDto userDto;
        boolean zAfter3;
        boolean z4;
        String subscriptionEnd3;
        String email3;
        String name;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("message/partial");
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0L)) : packageManager.queryIntentActivities(intent, 0);
        Intrinsics.m151741g(listQueryIntentActivities);
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String packageName = next.activityInfo.packageName;
            Intrinsics.m151743i(packageName, "packageName");
            if (StringExtensionsKt.m108764c(packageName, ".gm")) {
                break;
            }
            name = next.activityInfo.name;
            Intrinsics.m151743i(name, "name");
        } while (!StringsKt.m158007W(StringExtensionsKt.m108765d(name), "gmail", false, 2, null));
        Product product = Product.YEAR_SUBSCRIPTION;
        String str2 = "email";
        if (((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.getSecretPrefs(), product).invoke(purchasesChecker)).booleanValue()) {
            z2 = true;
        } else {
            Product product2 = Product.YEAR_SUBSCRIPTION_1;
            if (((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.getSecretPrefs(), product2).invoke(purchasesChecker)).booleanValue()) {
                z2 = true;
            } else {
                Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                if (Intrinsics.m151739e(userDto2 != null ? userDto2.getSubscription() : null, product.mo108386d())) {
                    userDto = (UserDto) profile.getUser().getValue();
                    if (userDto != null || (subscriptionEnd3 = userDto.getSubscriptionEnd()) == null) {
                        zAfter3 = false;
                    } else {
                        try {
                            zAfter3 = DateTime.f117260a.m108210k(subscriptionEnd3).after(new Date());
                        } catch (NumberFormatException e3) {
                            UserDto userDto3 = (UserDto) profile.getUser().getValue();
                            if (userDto3 == null || (email3 = userDto3.getEmail()) == null) {
                                email3 = "email";
                            }
                            LoggerKt.m108355b(e3, email3);
                            zAfter3 = false;
                        }
                    }
                    if (zAfter3) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } else {
                    UserDto userDto4 = (UserDto) profile.getUser().getValue();
                    if (Intrinsics.m151739e(userDto4 != null ? userDto4.getSubscription() : null, product2.mo108386d())) {
                        userDto = (UserDto) profile.getUser().getValue();
                        if (userDto != null) {
                            zAfter3 = false;
                        } else {
                            zAfter3 = false;
                        }
                        if (zAfter3) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        z4 = false;
                    }
                }
                if (z4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
        }
        if (z2) {
            str = "📘";
        } else {
            Profile profile2 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
            UserDto userDto5 = (UserDto) profile2.getUser().getValue();
            if (userDto5 == null || (subscriptionEnd2 = userDto5.getSubscriptionEnd()) == null) {
                zAfter = false;
            } else {
                try {
                    zAfter = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
                } catch (NumberFormatException e4) {
                    UserDto userDto6 = (UserDto) profile2.getUser().getValue();
                    if (userDto6 == null || (email2 = userDto6.getEmail()) == null) {
                        email2 = "email";
                    }
                    LoggerKt.m108355b(e4, email2);
                    zAfter = false;
                }
            }
            if (zAfter || ((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.getSecretPrefs(), Product.SUBSCRIPTION).invoke(purchasesChecker)).booleanValue() || ((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.getSecretPrefs(), Product.HALF_YEAR_SUBSCRIPTION).invoke(purchasesChecker)).booleanValue() || ((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.getSecretPrefs(), Product.YEAR_SUBSCRIPTION).invoke(purchasesChecker)).booleanValue() || ((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.getSecretPrefs(), Product.YEAR_SUBSCRIPTION_1).invoke(purchasesChecker)).booleanValue()) {
                str = "📗";
            } else {
                Profile profile3 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto7 = (UserDto) profile3.getUser().getValue();
                if (userDto7 == null || (subscriptionEnd = userDto7.getSubscriptionEnd()) == null) {
                    zAfter2 = false;
                } else {
                    try {
                        zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                    } catch (NumberFormatException e5) {
                        UserDto userDto8 = (UserDto) profile3.getUser().getValue();
                        if (userDto8 != null && (email = userDto8.getEmail()) != null) {
                            str2 = email;
                        }
                        LoggerKt.m108355b(e5, str2);
                        zAfter2 = false;
                    }
                }
                if (zAfter2 || ((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.getSecretPrefs(), Product.SUBSCRIPTION).invoke(purchasesChecker)).booleanValue() || ((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.getSecretPrefs(), Product.HALF_YEAR_SUBSCRIPTION).invoke(purchasesChecker)).booleanValue() || ((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.getSecretPrefs(), Product.YEAR_SUBSCRIPTION).invoke(purchasesChecker)).booleanValue() || ((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.getSecretPrefs(), Product.YEAR_SUBSCRIPTION_1).invoke(purchasesChecker)).booleanValue()) {
                    z3 = true;
                } else {
                    Product product3 = Product.PREMIUM;
                    Product product4 = Product.OFFLINE;
                    if ((product3 == product4 && purchasesChecker.getRegionManager().m108431m()) || ((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.getSecretPrefs(), product3).invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product3).invoke(purchasesChecker)).booleanValue() || ((Boolean) new ProfileKt$isPurchased$1(purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String(), product3).invoke(purchasesChecker)).booleanValue()) {
                        z3 = true;
                    } else {
                        Product product5 = Product.REWORD_PREMIUM;
                        if ((product5 == product4 && purchasesChecker.getRegionManager().m108431m()) || ((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.getSecretPrefs(), product5).invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product5).invoke(purchasesChecker)).booleanValue() || ((Boolean) new ProfileKt$isPurchased$1(purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String(), product5).invoke(purchasesChecker)).booleanValue()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    }
                }
                str = z3 ? "📕" : "";
            }
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String str3 = context.getString(R.string.f117602P7) + " " + str;
        String strM101036h = ContextExtensionsKt.m101036h(context);
        int iM101035g = ContextExtensionsKt.m101035g(context);
        StringBuilder sb = new StringBuilder();
        sb.append(iM101035g);
        String str4 = String.format(str3, Arrays.copyOf(new Object[]{strM101036h, sb.toString()}, 2));
        Intrinsics.m151743i(str4, "format(...)");
        intent.putExtra("android.intent.extra.SUBJECT", str4);
        if (body != null) {
            intent.putExtra("android.intent.extra.TEXT", body);
        }
        intent.putExtra("android.intent.extra.EMAIL", new String[]{remoteConfig.mo101051a("mail")});
        intent.addFlags(DriveFile.MODE_READ_ONLY);
        if (next == null) {
            context.startActivity(Intent.createChooser(intent, "Send email"));
            return;
        }
        ActivityInfo activityInfo = next.activityInfo;
        intent.setClassName(activityInfo.packageName, activityInfo.name);
        context.startActivity(intent);
    }
}
