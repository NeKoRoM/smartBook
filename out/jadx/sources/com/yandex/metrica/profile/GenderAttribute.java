package com.yandex.metrica.profile;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.C19884Bf;
import com.yandex.metrica.impl.p356ob.C19909Cf;
import com.yandex.metrica.impl.p356ob.C19934Df;
import com.yandex.metrica.impl.p356ob.C19959Ef;
import com.yandex.metrica.impl.p356ob.C20067In;
import com.yandex.metrica.impl.p356ob.C20871no;
import com.yandex.metrica.impl.p356ob.C20997sf;
import com.yandex.metrica.impl.p356ob.C21078vf;
import com.yandex.metrica.impl.p356ob.InterfaceC20034Hf;

/* JADX INFO: loaded from: classes13.dex */
public class GenderAttribute {

    /* JADX INFO: renamed from: a */
    private final C21078vf f149483a = new C21078vf("appmetrica_gender", new C20871no(), new C19934Df());

    /* JADX INFO: loaded from: classes2.dex */
    public enum Gender {
        MALE("M"),
        FEMALE("F"),
        OTHER("O");

        private final String mStringValue;

        Gender(String str) {
            this.mStringValue = str;
        }

        public String getStringValue() {
            return this.mStringValue;
        }
    }

    GenderAttribute() {
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC20034Hf> withValue(@NonNull Gender gender) {
        return new UserProfileUpdate<>(new C19959Ef(this.f149483a.m133171a(), gender.getStringValue(), new C20067In(), this.f149483a.m133172b(), new C20997sf(this.f149483a.m133173c())));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC20034Hf> withValueIfUndefined(@NonNull Gender gender) {
        return new UserProfileUpdate<>(new C19959Ef(this.f149483a.m133171a(), gender.getStringValue(), new C20067In(), this.f149483a.m133172b(), new C19909Cf(this.f149483a.m133173c())));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC20034Hf> withValueReset() {
        return new UserProfileUpdate<>(new C19884Bf(0, this.f149483a.m133171a(), this.f149483a.m133172b(), this.f149483a.m133173c()));
    }
}
