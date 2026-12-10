package com.fingerprintjs.android.fingerprint.info_providers;

import android.hardware.input.InputManager;
import android.view.InputDevice;
import com.fingerprintjs.android.fingerprint.tools.ExceptionSafeExecutorKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/info_providers/InputDevicesDataSourceImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/InputDeviceDataSource;", "Landroid/hardware/input/InputManager;", "inputDeviceManager", "<init>", "(Landroid/hardware/input/InputManager;)V", "", "Lcom/fingerprintjs/android/fingerprint/info_providers/InputDeviceData;", "a", "()Ljava/util/List;", "Landroid/hardware/input/InputManager;", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class InputDevicesDataSourceImpl implements InputDeviceDataSource {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final InputManager inputDeviceManager;

    public InputDevicesDataSourceImpl(InputManager inputDeviceManager) {
        Intrinsics.m151744j(inputDeviceManager, "inputDeviceManager");
        this.inputDeviceManager = inputDeviceManager;
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.InputDeviceDataSource
    /* JADX INFO: renamed from: a */
    public List mo66264a() {
        return (List) ExceptionSafeExecutorKt.m66378a(new Function0<List<? extends InputDeviceData>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.InputDevicesDataSourceImpl$getInputDeviceData$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                int[] inputDeviceIds = this.f72193g.inputDeviceManager.getInputDeviceIds();
                Intrinsics.m151743i(inputDeviceIds, "inputDeviceManager.inputDeviceIds");
                InputDevicesDataSourceImpl inputDevicesDataSourceImpl = this.f72193g;
                ArrayList arrayList = new ArrayList(inputDeviceIds.length);
                for (int i3 : inputDeviceIds) {
                    InputDevice inputDevice = inputDevicesDataSourceImpl.inputDeviceManager.getInputDevice(i3);
                    String strValueOf = String.valueOf(inputDevice.getVendorId());
                    String name = inputDevice.getName();
                    Intrinsics.m151743i(name, "inputDevice.name");
                    arrayList.add(new InputDeviceData(name, strValueOf));
                }
                return arrayList;
            }
        }, CollectionsKt.m151042n());
    }
}
