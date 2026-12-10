package com.mbridge.msdk.tracker.network.toolbox;

import com.mbridge.msdk.system.NoProGuard;
import com.mbridge.msdk.thrid.okhttp.Call;
import com.mbridge.msdk.thrid.okhttp.Connection;
import com.mbridge.msdk.thrid.okhttp.EventListener;
import com.mbridge.msdk.thrid.okhttp.Handshake;
import com.mbridge.msdk.thrid.okhttp.Protocol;
import com.mbridge.msdk.thrid.okhttp.Request;
import com.mbridge.msdk.thrid.okhttp.Response;
import com.mbridge.msdk.tracker.network.C17161q;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public class OKHTTPEventListener extends EventListener implements NoProGuard {
    private static String TAG = "OKHTTPEventListener";
    private final C17161q monitor;

    public OKHTTPEventListener(C17161q c17161q) {
        this.monitor = c17161q;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void callEnd(Call call) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114706a((IOException) null);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void callFailed(Call call, IOException iOException) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114706a(iOException);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void callStart(Call call) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114700a(call);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114720d("connection_end");
        this.monitor.m114703a(protocol, (IOException) null);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114703a(protocol, iOException);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114720d("connection_start");
        this.monitor.m114709a(inetSocketAddress, proxy);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void connectionAcquired(Call call, Connection connection) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114701a(connection);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void connectionReleased(Call call, Connection connection) {
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void dnsEnd(Call call, String str, List<InetAddress> list) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114720d("dns_end");
        this.monitor.m114710a(list);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void dnsStart(Call call, String str) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114720d("dns_start");
        this.monitor.m114697a();
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void requestBodyEnd(Call call, long j3) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114720d("request_body_end");
        this.monitor.m114722e(j3);
        this.monitor.m114720d("transmission_start");
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void requestBodyStart(Call call) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114720d("request_body_start");
        this.monitor.m114715c();
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void requestHeadersEnd(Call call, Request request) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114720d("request_header_end");
        this.monitor.m114704a(request);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void requestHeadersStart(Call call) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114720d("request_header_start");
        this.monitor.m114711b();
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void responseBodyEnd(Call call, long j3) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114720d("response_body_end");
        this.monitor.m114726h(j3);
        this.monitor.m114725g(j3);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void responseBodyStart(Call call) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114720d("response_body_start");
        this.monitor.m114721e();
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void responseHeadersEnd(Call call, Response response) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114720d("response_header_end");
        this.monitor.m114705a(response);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void responseHeadersStart(Call call) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114720d("response_header_start");
        this.monitor.m114718d();
        this.monitor.m114720d("transmission_end");
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void secureConnectEnd(Call call, Handshake handshake) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114720d("secure_connect_end");
        this.monitor.m114702a(handshake);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.EventListener
    public void secureConnectStart(Call call) {
        C17161q c17161q = this.monitor;
        if (c17161q == null) {
            return;
        }
        c17161q.m114720d("secure_connect_start");
    }
}
