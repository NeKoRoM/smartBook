package net.lingala.zip4j.p413io;

import java.io.IOException;
import java.io.OutputStream;
import net.lingala.zip4j.model.ZipModel;

/* JADX INFO: loaded from: classes12.dex */
public class ZipOutputStream extends DeflaterOutputStream {
    public ZipOutputStream(OutputStream outputStream, ZipModel zipModel) {
        super(outputStream, zipModel);
    }

    @Override // net.lingala.zip4j.p413io.DeflaterOutputStream, net.lingala.zip4j.p413io.CipherOutputStream, net.lingala.zip4j.p413io.BaseOutputStream, java.io.OutputStream
    public void write(int i3) throws IOException {
        write(new byte[]{(byte) i3}, 0, 1);
    }

    @Override // net.lingala.zip4j.p413io.DeflaterOutputStream, net.lingala.zip4j.p413io.CipherOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // net.lingala.zip4j.p413io.DeflaterOutputStream, net.lingala.zip4j.p413io.CipherOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) throws IOException {
        this.f183592k.update(bArr, i3, i4);
        super.write(bArr, i3, i4);
    }
}
