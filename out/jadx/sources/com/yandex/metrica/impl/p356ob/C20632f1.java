package com.yandex.metrica.impl.p356ob;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f1 */
/* JADX INFO: loaded from: classes13.dex */
public class C20632f1 implements Parcelable {
    public static final Parcelable.Creator<C20632f1> CREATOR = new b();

    /* JADX INFO: renamed from: a */
    @Nullable
    private ResultReceiver f147343a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private List<String> f147344b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private Map<String, String> f147345c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f1$a */
    class a implements Function0<C20243Q> {
        a(C20632f1 c20632f1) {
        }

        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            return C20219P0.m130902i().m130909e();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f1$b */
    /* JADX INFO: loaded from: classes2.dex */
    class b implements Parcelable.Creator<C20632f1> {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        public C20632f1 createFromParcel(Parcel parcel) {
            return new C20632f1(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public C20632f1[] newArray(int i3) {
            return new C20632f1[i3];
        }
    }

    protected C20632f1(Parcel parcel) {
        Bundle bundle = parcel.readBundle(ResultReceiverC20847n0.class.getClassLoader());
        if (bundle == null) {
            this.f147345c = new HashMap();
            return;
        }
        this.f147343a = (ResultReceiver) bundle.getParcelable("com.yandex.metrica.CounterConfiguration.receiver");
        this.f147344b = bundle.getStringArrayList("com.yandex.metrica.CounterConfiguration.identifiersList");
        this.f147345c = C21166ym.m133473a(bundle.getString("com.yandex.metrica.CounterConfiguration.clidsForVerification"));
    }

    public C20632f1(@Nullable List<String> list, @Nullable Map<String, String> map, @Nullable ResultReceiver resultReceiver) {
        this.f147344b = list;
        this.f147343a = resultReceiver;
        this.f147345c = map == null ? new HashMap() : new HashMap(map);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public Map<String, String> m132049a() {
        return this.f147345c;
    }

    /* JADX INFO: renamed from: a */
    public boolean m132050a(@NonNull C20262Qi c20262Qi) {
        return C20212Oi.m130890a(c20262Qi, this.f147344b, this.f147345c, new a(this));
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public List<String> m132051b() {
        return this.f147344b;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public ResultReceiver m132052c() {
        return this.f147343a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.yandex.metrica.CounterConfiguration.receiver", this.f147343a);
        if (this.f147344b != null) {
            bundle.putStringArrayList("com.yandex.metrica.CounterConfiguration.identifiersList", new ArrayList<>(this.f147344b));
        }
        Map<String, String> map = this.f147345c;
        if (map != null) {
            bundle.putString("com.yandex.metrica.CounterConfiguration.clidsForVerification", C21166ym.m133494c(map));
        }
        parcel.writeBundle(bundle);
    }
}
