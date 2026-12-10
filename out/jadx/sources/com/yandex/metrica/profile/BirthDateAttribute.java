package com.yandex.metrica.profile;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.AbstractC20943qf;
import com.yandex.metrica.impl.p356ob.C19884Bf;
import com.yandex.metrica.impl.p356ob.C19909Cf;
import com.yandex.metrica.impl.p356ob.C19934Df;
import com.yandex.metrica.impl.p356ob.C19959Ef;
import com.yandex.metrica.impl.p356ob.C20067In;
import com.yandex.metrica.impl.p356ob.C20871no;
import com.yandex.metrica.impl.p356ob.C20997sf;
import com.yandex.metrica.impl.p356ob.C21078vf;
import com.yandex.metrica.impl.p356ob.InterfaceC20034Hf;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public class BirthDateAttribute {

    /* JADX INFO: renamed from: a */
    private final C21078vf f149480a = new C21078vf("appmetrica_birth_date", new C20871no(), new C19934Df());

    BirthDateAttribute() {
    }

    /* JADX INFO: renamed from: b */
    private Calendar m133634b(int i3) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i3);
        return gregorianCalendar;
    }

    /* JADX INFO: renamed from: c */
    private Calendar m133635c(int i3, int i4) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i3);
        gregorianCalendar.set(2, i4 - 1);
        gregorianCalendar.set(5, 1);
        return gregorianCalendar;
    }

    /* JADX INFO: renamed from: d */
    private Calendar m133636d(int i3, int i4, int i5) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i3);
        gregorianCalendar.set(2, i4 - 1);
        gregorianCalendar.set(5, i5);
        return gregorianCalendar;
    }

    /* JADX INFO: renamed from: a */
    UserProfileUpdate m133637a(Calendar calendar, String str, AbstractC20943qf abstractC20943qf) {
        return new UserProfileUpdate(new C19959Ef(this.f149480a.m133171a(), new SimpleDateFormat(str).format(calendar.getTime()), new C20067In(), new C20871no(), abstractC20943qf));
    }

    public UserProfileUpdate<? extends InterfaceC20034Hf> withAge(int i3) {
        return m133637a(m133634b(Calendar.getInstance(Locale.US).get(1) - i3), "yyyy", new C20997sf(this.f149480a.m133173c()));
    }

    public UserProfileUpdate<? extends InterfaceC20034Hf> withAgeIfUndefined(int i3) {
        return m133637a(m133634b(Calendar.getInstance(Locale.US).get(1) - i3), "yyyy", new C19909Cf(this.f149480a.m133173c()));
    }

    public UserProfileUpdate<? extends InterfaceC20034Hf> withBirthDate(int i3) {
        return m133637a(m133634b(i3), "yyyy", new C20997sf(this.f149480a.m133173c()));
    }

    public UserProfileUpdate<? extends InterfaceC20034Hf> withBirthDate(int i3, int i4) {
        return m133637a(m133635c(i3, i4), "yyyy-MM", new C20997sf(this.f149480a.m133173c()));
    }

    public UserProfileUpdate<? extends InterfaceC20034Hf> withBirthDate(int i3, int i4, int i5) {
        return m133637a(m133636d(i3, i4, i5), "yyyy-MM-dd", new C20997sf(this.f149480a.m133173c()));
    }

    public UserProfileUpdate<? extends InterfaceC20034Hf> withBirthDate(@NonNull Calendar calendar) {
        return m133637a(calendar, "yyyy-MM-dd", new C20997sf(this.f149480a.m133173c()));
    }

    public UserProfileUpdate<? extends InterfaceC20034Hf> withBirthDateIfUndefined(int i3) {
        return m133637a(m133634b(i3), "yyyy", new C19909Cf(this.f149480a.m133173c()));
    }

    public UserProfileUpdate<? extends InterfaceC20034Hf> withBirthDateIfUndefined(int i3, int i4) {
        return m133637a(m133635c(i3, i4), "yyyy-MM", new C19909Cf(this.f149480a.m133173c()));
    }

    public UserProfileUpdate<? extends InterfaceC20034Hf> withBirthDateIfUndefined(int i3, int i4, int i5) {
        return m133637a(m133636d(i3, i4, i5), "yyyy-MM-dd", new C19909Cf(this.f149480a.m133173c()));
    }

    public UserProfileUpdate<? extends InterfaceC20034Hf> withBirthDateIfUndefined(@NonNull Calendar calendar) {
        return m133637a(calendar, "yyyy-MM-dd", new C19909Cf(this.f149480a.m133173c()));
    }

    public UserProfileUpdate<? extends InterfaceC20034Hf> withValueReset() {
        return new UserProfileUpdate<>(new C19884Bf(0, this.f149480a.m133171a(), new C20871no(), new C19934Df()));
    }
}
