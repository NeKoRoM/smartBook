package ru.yoomoney.sdk.auth.phone.countries;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.auth.api.model.CountryCallingCode;

/* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.countries.a */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class C26707a extends FunctionReferenceImpl implements Function1<CountryCallingCode, Unit> {
    public C26707a(PhoneCountriesFragment phoneCountriesFragment) {
        super(1, phoneCountriesFragment, PhoneCountriesFragment.class, "onItemSelect", "onItemSelect(Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CountryCallingCode p2 = (CountryCallingCode) obj;
        Intrinsics.m151744j(p2, "p0");
        ((PhoneCountriesFragment) this.receiver).onItemSelect(p2);
        return Unit.f175455a;
    }
}
