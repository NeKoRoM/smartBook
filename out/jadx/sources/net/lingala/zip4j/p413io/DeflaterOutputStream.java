package net.lingala.zip4j.p413io;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.Deflater;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipModel;
import net.lingala.zip4j.model.ZipParameters;

/* JADX INFO: loaded from: classes10.dex */
public class DeflaterOutputStream extends CipherOutputStream {

    /* JADX INFO: renamed from: o */
    private byte[] f183596o;

    /* JADX INFO: renamed from: p */
    protected Deflater f183597p;

    /* JADX INFO: renamed from: q */
    private boolean f183598q;

    public DeflaterOutputStream(OutputStream outputStream, ZipModel zipModel) {
        super(outputStream, zipModel);
        this.f183597p = new Deflater();
        this.f183596o = new byte[4096];
        this.f183598q = false;
    }

    /* JADX INFO: renamed from: m */
    private void m161263m() throws IOException {
        Deflater deflater = this.f183597p;
        byte[] bArr = this.f183596o;
        int iDeflate = deflater.deflate(bArr, 0, bArr.length);
        if (iDeflate > 0) {
            if (this.f183597p.finished()) {
                iDeflate -= 4;
            }
            if (this.f183598q) {
                super.write(this.f183596o, 0, iDeflate);
            } else {
                super.write(this.f183596o, 2, iDeflate - 2);
                this.f183598q = true;
            }
        }
    }

    @Override // net.lingala.zip4j.p413io.CipherOutputStream
    /* JADX INFO: renamed from: a */
    public void mo161260a() throws ZipException, IOException {
        if (this.f183589h.m161463c() == 8) {
            if (!this.f183597p.finished()) {
                this.f183597p.finish();
                while (!this.f183597p.finished()) {
                    m161263m();
                }
            }
            this.f183598q = false;
        }
        super.mo161260a();
    }

    @Override // net.lingala.zip4j.p413io.CipherOutputStream
    /* JADX INFO: renamed from: e */
    public void mo161261e() throws ZipException {
        super.mo161261e();
    }

    @Override // net.lingala.zip4j.p413io.CipherOutputStream
    /* JADX INFO: renamed from: l */
    public void mo161262l(File file, ZipParameters zipParameters) throws ZipException {
        super.mo161262l(file, zipParameters);
        if (zipParameters.m161463c() == 8) {
            this.f183597p.reset();
            if ((zipParameters.m161462b() < 0 || zipParameters.m161462b() > 9) && zipParameters.m161462b() != -1) {
                throw new ZipException("invalid compression level for deflater. compression level should be in the range of 0-9");
            }
            this.f183597p.setLevel(zipParameters.m161462b());
        }
    }

    @Override // net.lingala.zip4j.p413io.CipherOutputStream, net.lingala.zip4j.p413io.BaseOutputStream, java.io.OutputStream
    public void write(int i3) throws IOException {
        write(new byte[]{(byte) i3}, 0, 1);
    }

    @Override // net.lingala.zip4j.p413io.CipherOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // net.lingala.zip4j.p413io.CipherOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) throws IOException {
        if (this.f183589h.m161463c() != 8) {
            super.write(bArr, i3, i4);
            return;
        }
        this.f183597p.setInput(bArr, i3, i4);
        while (!this.f183597p.needsInput()) {
            m161263m();
        }
    }
}
