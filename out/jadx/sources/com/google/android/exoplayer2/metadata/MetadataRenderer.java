package com.google.android.exoplayer2.metadata;

import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.AbstractC10020r1;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class MetadataRenderer extends BaseRenderer implements Handler.Callback {

    /* JADX INFO: renamed from: A */
    private Metadata f76547A;

    /* JADX INFO: renamed from: B */
    private long f76548B;

    /* JADX INFO: renamed from: r */
    private final MetadataDecoderFactory f76549r;

    /* JADX INFO: renamed from: s */
    private final MetadataOutput f76550s;

    /* JADX INFO: renamed from: t */
    private final Handler f76551t;

    /* JADX INFO: renamed from: u */
    private final MetadataInputBuffer f76552u;

    /* JADX INFO: renamed from: v */
    private final boolean f76553v;

    /* JADX INFO: renamed from: w */
    private MetadataDecoder f76554w;

    /* JADX INFO: renamed from: x */
    private boolean f76555x;

    /* JADX INFO: renamed from: y */
    private boolean f76556y;

    /* JADX INFO: renamed from: z */
    private long f76557z;

    /* JADX INFO: renamed from: B */
    private void m70278B(Metadata metadata, List list) {
        for (int i3 = 0; i3 < metadata.m70272e(); i3++) {
            Format formatMo69030v = metadata.m70271d(i3).mo69030v();
            if (formatMo69030v == null || !this.f76549r.mo70276a(formatMo69030v)) {
                list.add(metadata.m70271d(i3));
            } else {
                MetadataDecoder metadataDecoderMo70277b = this.f76549r.mo70277b(formatMo69030v);
                byte[] bArr = (byte[]) Assertions.m73586e(metadata.m70271d(i3).mo69029u());
                this.f76552u.mo69043b();
                this.f76552u.m69062n(bArr.length);
                ((ByteBuffer) Util.m74036j(this.f76552u.f75032f)).put(bArr);
                this.f76552u.m69063p();
                Metadata metadataMo70275a = metadataDecoderMo70277b.mo70275a(this.f76552u);
                if (metadataMo70275a != null) {
                    m70278B(metadataMo70275a, list);
                }
            }
        }
    }

    /* JADX INFO: renamed from: C */
    private long m70279C(long j3) {
        Assertions.m73588g(j3 != C16907C.TIME_UNSET);
        Assertions.m73588g(this.f76548B != C16907C.TIME_UNSET);
        return j3 - this.f76548B;
    }

    /* JADX INFO: renamed from: D */
    private void m70280D(Metadata metadata) {
        Handler handler = this.f76551t;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            m70281E(metadata);
        }
    }

    /* JADX INFO: renamed from: E */
    private void m70281E(Metadata metadata) {
        this.f76550s.onMetadata(metadata);
    }

    /* JADX INFO: renamed from: F */
    private boolean m70282F(long j3) {
        boolean z2;
        Metadata metadata = this.f76547A;
        if (metadata == null || (!this.f76553v && metadata.f76545c > m70279C(j3))) {
            z2 = false;
        } else {
            m70280D(this.f76547A);
            this.f76547A = null;
            z2 = true;
        }
        if (this.f76555x && this.f76547A == null) {
            this.f76556y = true;
        }
        return z2;
    }

    /* JADX INFO: renamed from: G */
    private void m70283G() {
        if (this.f76555x || this.f76547A != null) {
            return;
        }
        this.f76552u.mo69043b();
        FormatHolder formatHolderM67214k = m67214k();
        int iM67228y = m67228y(formatHolderM67214k, this.f76552u, 0);
        if (iM67228y != -4) {
            if (iM67228y == -5) {
                this.f76557z = ((Format) Assertions.m73586e(formatHolderM67214k.f73643b)).f73601r;
            }
        } else {
            if (this.f76552u.m69048h()) {
                this.f76555x = true;
                return;
            }
            MetadataInputBuffer metadataInputBuffer = this.f76552u;
            metadataInputBuffer.f76546l = this.f76557z;
            metadataInputBuffer.m69063p();
            Metadata metadataMo70275a = ((MetadataDecoder) Util.m74036j(this.f76554w)).mo70275a(this.f76552u);
            if (metadataMo70275a != null) {
                ArrayList arrayList = new ArrayList(metadataMo70275a.m70272e());
                m70278B(metadataMo70275a, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.f76547A = new Metadata(m70279C(this.f76552u.f75034h), arrayList);
            }
        }
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* JADX INFO: renamed from: a */
    public int mo67966a(Format format) {
        if (this.f76549r.mo70276a(format)) {
            return AbstractC10020r1.m70603b(format.f73584I == 0 ? 4 : 2);
        }
        return AbstractC10020r1.m70603b(0);
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        m70281E((Metadata) message.obj);
        return true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        return this.f76556y;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: p */
    protected void mo67219p() {
        this.f76547A = null;
        this.f76554w = null;
        this.f76548B = C16907C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: r */
    protected void mo67221r(long j3, boolean z2) {
        this.f76547A = null;
        this.f76555x = false;
        this.f76556y = false;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long j3, long j4) {
        boolean zM70282F = true;
        while (zM70282F) {
            m70283G();
            zM70282F = m70282F(j3);
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: x */
    protected void mo67227x(Format[] formatArr, long j3, long j4) {
        this.f76554w = this.f76549r.mo70277b(formatArr[0]);
        Metadata metadata = this.f76547A;
        if (metadata != null) {
            this.f76547A = metadata.m70270c((metadata.f76545c + this.f76548B) - j4);
        }
        this.f76548B = j4;
    }
}
