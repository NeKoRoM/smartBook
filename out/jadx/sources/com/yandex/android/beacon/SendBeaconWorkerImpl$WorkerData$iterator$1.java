package com.yandex.android.beacon;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001d\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u0007\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"com/yandex/android/beacon/SendBeaconWorkerImpl$WorkerData$iterator$1", "", "Lcom/yandex/android/beacon/BeaconItem;", "", "hasNext", "()Z", "a", "()Lcom/yandex/android/beacon/BeaconItem;", "", "remove", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/android/beacon/BeaconItem;", "getLast", "setLast", "(Lcom/yandex/android/beacon/BeaconItem;)V", "last", "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class SendBeaconWorkerImpl$WorkerData$iterator$1 implements Iterator<BeaconItem>, KMutableIterator {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private BeaconItem last;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Iterator f131584c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ SendBeaconWorkerImpl.WorkerData f131585d;

    SendBeaconWorkerImpl$WorkerData$iterator$1(Iterator it, SendBeaconWorkerImpl.WorkerData workerData) {
        this.f131584c = it;
        this.f131585d = workerData;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BeaconItem next() {
        BeaconItem item = (BeaconItem) this.f131584c.next();
        this.last = item;
        Intrinsics.m151743i(item, "item");
        return item;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f131584c.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f131584c.remove();
        SendBeaconDb sendBeaconDb = this.f131585d.db;
        BeaconItem beaconItem = this.last;
        sendBeaconDb.m119892g(beaconItem != null ? beaconItem.mo119876a() : null);
        this.f131585d.m119925g();
    }
}
