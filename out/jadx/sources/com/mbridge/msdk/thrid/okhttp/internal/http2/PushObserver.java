package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.mbridge.msdk.thrid.okio.BufferedSource;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public interface PushObserver {
    public static final PushObserver CANCEL = new PushObserver() { // from class: com.mbridge.msdk.thrid.okhttp.internal.http2.PushObserver.1
        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.PushObserver
        public boolean onData(int i3, BufferedSource bufferedSource, int i4, boolean z2) throws IOException {
            bufferedSource.skip(i4);
            return true;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.PushObserver
        public boolean onHeaders(int i3, List<Header> list, boolean z2) {
            return true;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.PushObserver
        public boolean onRequest(int i3, List<Header> list) {
            return true;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.PushObserver
        public void onReset(int i3, ErrorCode errorCode) {
        }
    };

    boolean onData(int i3, BufferedSource bufferedSource, int i4, boolean z2) throws IOException;

    boolean onHeaders(int i3, List<Header> list, boolean z2);

    boolean onRequest(int i3, List<Header> list);

    void onReset(int i3, ErrorCode errorCode);
}
