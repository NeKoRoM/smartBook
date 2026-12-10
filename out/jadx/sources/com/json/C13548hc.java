package com.json;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.utils.IronSourceStorageUtils;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.hc */
/* JADX INFO: loaded from: classes10.dex */
public class C13548hc {

    /* JADX INFO: renamed from: a */
    private final Context f100550a;

    /* JADX INFO: renamed from: b */
    private final C13979ra f100551b;

    /* JADX INFO: renamed from: c */
    private final HandlerC13511gc f100552c;

    /* JADX INFO: renamed from: d */
    private final C13557hl f100553d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC13358ce f100554e = C13439el.m94407N().mo94422f();

    /* JADX INFO: renamed from: com.ironsource.hc$a */
    /* JADX INFO: loaded from: classes5.dex */
    class a implements InterfaceC13559hn {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC13559hn f100555a;

        /* JADX INFO: renamed from: com.ironsource.hc$a$a, reason: collision with other inner class name */
        class C28350a extends JSONObject {
            C28350a() throws JSONException {
                put("lastReferencedTime", System.currentTimeMillis());
            }
        }

        a(InterfaceC13559hn interfaceC13559hn) {
            this.f100555a = interfaceC13559hn;
        }

        @Override // com.json.InterfaceC13559hn
        /* JADX INFO: renamed from: a */
        public void mo93775a(C14325zf c14325zf) {
            this.f100555a.mo93775a(c14325zf);
            try {
                C13548hc.this.f100553d.m95235a(c14325zf.getName(), new C28350a());
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
        }

        @Override // com.json.InterfaceC13559hn
        /* JADX INFO: renamed from: a */
        public void mo93776a(C14325zf c14325zf, C13984rf c13984rf) {
            this.f100555a.mo93776a(c14325zf, c13984rf);
        }
    }

    public C13548hc(Context context, C13979ra c13979ra, HandlerC13511gc handlerC13511gc, C13557hl c13557hl) {
        this.f100550a = context;
        this.f100551b = c13979ra;
        this.f100552c = handlerC13511gc;
        this.f100553d = c13557hl;
    }

    /* JADX INFO: renamed from: a */
    public void m95145a(C14325zf c14325zf) throws Exception {
        if (c14325zf.exists()) {
            if (!c14325zf.delete()) {
                throw new Exception("Failed to delete file");
            }
            this.f100553d.m95234a(c14325zf.getName());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m95146a(C14325zf c14325zf, String str, int i3, int i4, InterfaceC13559hn interfaceC13559hn) throws Exception {
        if (TextUtils.isEmpty(str)) {
            throw new Exception(C13474fc.a.f100175a);
        }
        if (this.f100554e.mo93915a(this.f100551b.m97708a()) <= 0) {
            throw new Exception(C14244x8.f104548A);
        }
        if (!C13977r8.m97698h(this.f100550a)) {
            throw new Exception(C14244x8.f104550C);
        }
        this.f100552c.m94814a(c14325zf.getPath(), new a(interfaceC13559hn));
        if (!c14325zf.exists()) {
            this.f100551b.mo94222a(c14325zf, str, i3, i4, this.f100552c);
            return;
        }
        Message message = new Message();
        message.obj = c14325zf;
        message.what = 1015;
        this.f100552c.sendMessage(message);
    }

    /* JADX INFO: renamed from: a */
    public void m95147a(C14325zf c14325zf, JSONObject jSONObject) throws Exception {
        if (jSONObject == null) {
            throw new Exception("Missing attributes to update");
        }
        if (!c14325zf.exists()) {
            throw new Exception("File does not exist");
        }
        if (!this.f100553d.m95238b(c14325zf.getName(), jSONObject)) {
            throw new Exception("Failed to update attribute");
        }
    }

    /* JADX INFO: renamed from: b */
    public void m95148b(C14325zf c14325zf) throws Exception {
        if (c14325zf.exists()) {
            ArrayList<C14325zf> filesInFolderRecursive = IronSourceStorageUtils.getFilesInFolderRecursive(c14325zf);
            if (!IronSourceStorageUtils.deleteFolderContentRecursive(c14325zf) || !c14325zf.delete()) {
                throw new Exception("Failed to delete folder");
            }
            this.f100553d.m95236a(filesInFolderRecursive);
        }
    }

    /* JADX INFO: renamed from: c */
    public JSONObject m95149c(C14325zf c14325zf) throws Exception {
        if (c14325zf.exists()) {
            return IronSourceStorageUtils.buildFilesMapOfDirectory(c14325zf, this.f100553d.m95237b());
        }
        throw new Exception("Folder does not exist");
    }

    /* JADX INFO: renamed from: d */
    public long m95150d(C14325zf c14325zf) throws Exception {
        if (c14325zf.exists()) {
            return IronSourceStorageUtils.getTotalSizeOfDir(c14325zf);
        }
        throw new Exception("Folder does not exist");
    }
}
