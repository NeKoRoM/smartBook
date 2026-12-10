package androidx.compose.p005ui.autofill;

import com.applovin.sdk.AppLovinEventParameters;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\"6\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000j\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002`\u00038\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u0012\u0004\b\u0006\u0010\u0007\"\u001e\u0010\f\u001a\u00020\u0002*\u00020\u00018@X\u0081\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\u0004\u0010\t¨\u0006\r"}, m150671d2 = {"Ljava/util/HashMap;", "Landroidx/compose/ui/autofill/AutofillType;", "", "Lkotlin/collections/HashMap;", "a", "Ljava/util/HashMap;", "getAndroidAutofillTypes$annotations", "()V", "androidAutofillTypes", "(Landroidx/compose/ui/autofill/AutofillType;)Ljava/lang/String;", "getAndroidType$annotations", "(Landroidx/compose/ui/autofill/AutofillType;)V", "androidType", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidAutofillType_androidKt {

    /* JADX INFO: renamed from: a */
    private static final HashMap f26028a = MapsKt.m151208m(TuplesKt.m150704a(AutofillType.EmailAddress, "emailAddress"), TuplesKt.m150704a(AutofillType.Username, AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER), TuplesKt.m150704a(AutofillType.Password, "password"), TuplesKt.m150704a(AutofillType.NewUsername, "newUsername"), TuplesKt.m150704a(AutofillType.NewPassword, "newPassword"), TuplesKt.m150704a(AutofillType.PostalAddress, "postalAddress"), TuplesKt.m150704a(AutofillType.PostalCode, "postalCode"), TuplesKt.m150704a(AutofillType.CreditCardNumber, "creditCardNumber"), TuplesKt.m150704a(AutofillType.CreditCardSecurityCode, "creditCardSecurityCode"), TuplesKt.m150704a(AutofillType.CreditCardExpirationDate, "creditCardExpirationDate"), TuplesKt.m150704a(AutofillType.CreditCardExpirationMonth, "creditCardExpirationMonth"), TuplesKt.m150704a(AutofillType.CreditCardExpirationYear, "creditCardExpirationYear"), TuplesKt.m150704a(AutofillType.CreditCardExpirationDay, "creditCardExpirationDay"), TuplesKt.m150704a(AutofillType.AddressCountry, "addressCountry"), TuplesKt.m150704a(AutofillType.AddressRegion, "addressRegion"), TuplesKt.m150704a(AutofillType.AddressLocality, "addressLocality"), TuplesKt.m150704a(AutofillType.AddressStreet, "streetAddress"), TuplesKt.m150704a(AutofillType.AddressAuxiliaryDetails, "extendedAddress"), TuplesKt.m150704a(AutofillType.PostalCodeExtended, "extendedPostalCode"), TuplesKt.m150704a(AutofillType.PersonFullName, "personName"), TuplesKt.m150704a(AutofillType.PersonFirstName, "personGivenName"), TuplesKt.m150704a(AutofillType.PersonLastName, "personFamilyName"), TuplesKt.m150704a(AutofillType.PersonMiddleName, "personMiddleName"), TuplesKt.m150704a(AutofillType.PersonMiddleInitial, "personMiddleInitial"), TuplesKt.m150704a(AutofillType.PersonNamePrefix, "personNamePrefix"), TuplesKt.m150704a(AutofillType.PersonNameSuffix, "personNameSuffix"), TuplesKt.m150704a(AutofillType.PhoneNumber, "phoneNumber"), TuplesKt.m150704a(AutofillType.PhoneNumberDevice, "phoneNumberDevice"), TuplesKt.m150704a(AutofillType.PhoneCountryCode, "phoneCountryCode"), TuplesKt.m150704a(AutofillType.PhoneNumberNational, "phoneNational"), TuplesKt.m150704a(AutofillType.Gender, "gender"), TuplesKt.m150704a(AutofillType.BirthDateFull, "birthDateFull"), TuplesKt.m150704a(AutofillType.BirthDateDay, "birthDateDay"), TuplesKt.m150704a(AutofillType.BirthDateMonth, "birthDateMonth"), TuplesKt.m150704a(AutofillType.BirthDateYear, "birthDateYear"), TuplesKt.m150704a(AutofillType.SmsOtpCode, "smsOTPCode"));

    /* JADX INFO: renamed from: a */
    public static final String m16992a(AutofillType autofillType) {
        String str = (String) f26028a.get(autofillType);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("Unsupported autofill type");
    }
}
