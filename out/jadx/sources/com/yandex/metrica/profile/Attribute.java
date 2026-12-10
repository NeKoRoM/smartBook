package com.yandex.metrica.profile;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.C20017Gn;
import com.yandex.metrica.impl.p356ob.C20066Im;
import com.yandex.metrica.impl.p356ob.C20192Nn;
import com.yandex.metrica.impl.p356ob.C21105wf;
import com.yandex.metrica.impl.p356ob.C21132xf;

/* JADX INFO: loaded from: classes4.dex */
public class Attribute {
    @NonNull
    public static BirthDateAttribute birthDate() {
        return new BirthDateAttribute();
    }

    @NonNull
    public static BooleanAttribute customBoolean(@NonNull String str) {
        return new BooleanAttribute(str, new C21105wf(), new C21132xf(new C20017Gn(100)));
    }

    @NonNull
    public static CounterAttribute customCounter(@NonNull String str) {
        return new CounterAttribute(str, new C21105wf(), new C21132xf(new C20017Gn(100)));
    }

    @NonNull
    public static NumberAttribute customNumber(@NonNull String str) {
        return new NumberAttribute(str, new C21105wf(), new C21132xf(new C20017Gn(100)));
    }

    @NonNull
    public static StringAttribute customString(@NonNull String str) {
        return new StringAttribute(str, new C20192Nn(200, "String attribute \"" + str + "\"", C20066Im.m130544g()), new C21105wf(), new C21132xf(new C20017Gn(100)));
    }

    @NonNull
    public static GenderAttribute gender() {
        return new GenderAttribute();
    }

    @NonNull
    public static NameAttribute name() {
        return new NameAttribute();
    }

    @NonNull
    public static NotificationsEnabledAttribute notificationsEnabled() {
        return new NotificationsEnabledAttribute();
    }
}
