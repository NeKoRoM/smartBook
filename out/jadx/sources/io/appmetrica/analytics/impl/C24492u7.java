package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.u7 */
/* JADX INFO: loaded from: classes7.dex */
public final class C24492u7 implements Converter {

    /* JADX INFO: renamed from: a */
    public final C24414r7 f165816a;

    /* JADX WARN: Multi-variable type inference failed */
    public C24492u7() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C24492u7(@NotNull C24414r7 c24414r7) {
        this.f165816a = c24414r7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C24492u7(C24414r7 c24414r7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new C24414r7(null, 1, 0 == true ? 1 : 0) : c24414r7);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ContentValues fromModel(@NotNull C24466t7 c24466t7) {
        ContentValues contentValues = new ContentValues();
        Long l2 = c24466t7.f165759a;
        if (l2 != null) {
            contentValues.put("id", Long.valueOf(l2.longValue()));
        }
        EnumC23928Yj enumC23928Yj = c24466t7.f165760b;
        if (enumC23928Yj != null) {
            contentValues.put("type", Integer.valueOf(enumC23928Yj.f164227a));
        }
        String str = c24466t7.f165761c;
        if (str != null) {
            contentValues.put("report_request_parameters", str);
        }
        C24414r7 c24414r7 = this.f165816a;
        contentValues.put("session_description", MessageNano.toByteArray(c24414r7.f165636a.fromModel(c24466t7.f165762d)));
        return contentValues;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24466t7 toModel(@NotNull ContentValues contentValues) {
        EnumC23928Yj enumC23928Yj;
        Long asLong = contentValues.getAsLong("id");
        Integer asInteger = contentValues.getAsInteger("type");
        if (asInteger != null) {
            int iIntValue = asInteger.intValue();
            enumC23928Yj = EnumC23928Yj.FOREGROUND;
            if (iIntValue != 0 && iIntValue == 1) {
                enumC23928Yj = EnumC23928Yj.BACKGROUND;
            }
        } else {
            enumC23928Yj = null;
        }
        return new C24466t7(asLong, enumC23928Yj, contentValues.getAsString("report_request_parameters"), this.f165816a.toModel(contentValues.getAsByteArray("session_description")));
    }
}
