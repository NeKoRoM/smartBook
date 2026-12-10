package com.yandex.metrica.impl.p356ob;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ci */
/* JADX INFO: loaded from: classes4.dex */
class C20567ci {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Socket f147147a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC20676gi f147148b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final Map<String, InterfaceC20539bi> f147149c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20703hi f147150d;

    C20567ci(@NonNull Socket socket, @NonNull InterfaceC20676gi interfaceC20676gi, @NonNull Map<String, InterfaceC20539bi> map, @NonNull C20703hi c20703hi) {
        this.f147147a = socket;
        this.f147148b = interfaceC20676gi;
        this.f147149c = map;
        this.f147150d = c20703hi;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004f A[Catch: all -> 0x0038, TryCatch #3 {all -> 0x0038, blocks: (B:4:0x0018, B:6:0x0027, B:8:0x002f, B:13:0x003a, B:15:0x004a, B:18:0x005a, B:20:0x006c, B:22:0x0086, B:23:0x008a, B:24:0x0094, B:26:0x009a, B:16:0x004f), top: B:49:0x0018 }] */
    /* JADX INFO: renamed from: a */
    public void m131890a() {
        BufferedReader bufferedReader = null;
        String strSubstring = null;
        try {
            try {
                this.f147147a.setSoTimeout(1000);
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(this.f147147a.getInputStream()));
                try {
                    this.f147150d.m132234a();
                    String line = bufferedReader2.readLine();
                    if (TextUtils.isEmpty(line) || !(line.startsWith("GET /") || line.startsWith("POST /"))) {
                        ((RunnableC20757ji) this.f147148b).m132369a("invalid_route", line);
                    } else {
                        int iIndexOf = line.indexOf(47) + 1;
                        int iIndexOf2 = line.indexOf(32, iIndexOf);
                        if (iIndexOf2 > 0) {
                            strSubstring = line.substring(iIndexOf, iIndexOf2);
                        } else {
                            ((RunnableC20757ji) this.f147148b).m132369a("invalid_route", line);
                        }
                    }
                    if (strSubstring != null) {
                        Uri uri = Uri.parse(strSubstring);
                        InterfaceC20539bi interfaceC20539bi = this.f147149c.get(uri.getPath());
                        if (interfaceC20539bi != null) {
                            AbstractC20511ai abstractC20511aiMo131869a = interfaceC20539bi.mo131869a(this.f147147a, uri, this.f147150d);
                            if (abstractC20511aiMo131869a.f147023c.f145081b.equals(abstractC20511aiMo131869a.f147024d.getQueryParameter("t"))) {
                                abstractC20511aiMo131869a.mo131024a();
                            } else {
                                ((RunnableC20757ji) abstractC20511aiMo131869a.f147022b).m132367a("request_with_wrong_token");
                            }
                        } else {
                            ((RunnableC20757ji) this.f147148b).m132369a("request_to_unknown_path", strSubstring);
                        }
                    }
                    bufferedReader2.close();
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    try {
                        ((RunnableC20757ji) this.f147148b).m132370a("LocalHttpServer exception", th);
                        if (bufferedReader == null) {
                        } else {
                            bufferedReader.close();
                        }
                    } catch (Throwable th2) {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused) {
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
