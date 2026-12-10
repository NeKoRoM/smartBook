package com.kursx.smartbook.shared;

import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.prefs.Preferences;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a)\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/shared/EncrDataImpl;", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "", "a", "(Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/common/RemoteConfig;)Ljava/lang/String;", "shared_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class EncrDataImplKt {
    /* JADX WARN: Code duplicated, block: B:30:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00af  */
    /* JADX INFO: renamed from: a */
    public static final String m108272a(EncrDataImpl encrDataImpl, PurchasesChecker purchasesChecker, Preferences prefs, RemoteConfig remoteConfig) {
        boolean z2;
        boolean z3;
        boolean zAfter;
        String subscriptionEnd;
        String email;
        Intrinsics.m151744j(encrDataImpl, "<this>");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        String strM119170r = encrDataImpl.getPreferences().m119170r(ASCIISecrets.f117213a.m108157z(), null);
        if (strM119170r == null) {
            String strMo101051a = remoteConfig.mo101051a("default_transcription_word_translator");
            boolean z4 = false;
            if (strMo101051a.length() > 0) {
                Product product = Product.SUBSCRIPTION;
                if (((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.getSecretPrefs(), product).invoke(purchasesChecker)).booleanValue()) {
                    z2 = true;
                } else {
                    Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    UserDto userDto = (UserDto) profile.getUser().getValue();
                    if (Intrinsics.m151739e(userDto != null ? userDto.getSubscription() : null, product.mo108386d())) {
                        UserDto userDto2 = (UserDto) profile.getUser().getValue();
                        if (userDto2 == null || (subscriptionEnd = userDto2.getSubscriptionEnd()) == null) {
                            zAfter = false;
                        } else {
                            try {
                                zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                            } catch (NumberFormatException e3) {
                                UserDto userDto3 = (UserDto) profile.getUser().getValue();
                                if (userDto3 == null || (email = userDto3.getEmail()) == null) {
                                    email = "email";
                                }
                                LoggerKt.m108355b(e3, email);
                                zAfter = false;
                            }
                        }
                        if (zAfter) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    z4 = true;
                }
            }
            strM119170r = z4 ? strMo101051a : null;
        }
        return strM119170r == null ? prefs.m104952n() : strM119170r;
    }
}
