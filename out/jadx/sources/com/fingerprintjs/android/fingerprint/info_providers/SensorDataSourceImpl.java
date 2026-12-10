package com.fingerprintjs.android.fingerprint.info_providers;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.fingerprintjs.android.fingerprint.tools.ExceptionSafeExecutorKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/info_providers/SensorDataSourceImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/SensorDataSource;", "Landroid/hardware/SensorManager;", "sensorManager", "<init>", "(Landroid/hardware/SensorManager;)V", "", "Lcom/fingerprintjs/android/fingerprint/info_providers/SensorData;", "a", "()Ljava/util/List;", "Landroid/hardware/SensorManager;", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SensorDataSourceImpl implements SensorDataSource {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SensorManager sensorManager;

    public SensorDataSourceImpl(SensorManager sensorManager) {
        Intrinsics.m151744j(sensorManager, "sensorManager");
        this.sensorManager = sensorManager;
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SensorDataSource
    /* JADX INFO: renamed from: a */
    public List mo66294a() {
        return (List) ExceptionSafeExecutorKt.m66378a(new Function0<List<? extends SensorData>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.SensorDataSourceImpl$sensors$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                List<Sensor> sensorList = this.f72215g.sensorManager.getSensorList(-1);
                Intrinsics.m151743i(sensorList, "sensorManager.getSensorList(Sensor.TYPE_ALL)");
                List<Sensor> list = sensorList;
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                for (Sensor sensor : list) {
                    String name = sensor.getName();
                    Intrinsics.m151743i(name, "it.name");
                    String vendor = sensor.getVendor();
                    Intrinsics.m151743i(vendor, "it.vendor");
                    arrayList.add(new SensorData(name, vendor));
                }
                return arrayList;
            }
        }, CollectionsKt.m151042n());
    }
}
