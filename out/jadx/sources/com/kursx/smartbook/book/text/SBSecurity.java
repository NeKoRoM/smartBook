package com.kursx.smartbook.book.text;

import android.util.Base64;
import com.google.gson.Gson;
import com.json.C13474fc;
import com.json.C14170v8;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.p211db.BookException;
import com.kursx.smartbook.p211db.BookNotFound;
import com.kursx.smartbook.p211db.BrokenBookException;
import com.kursx.smartbook.p211db.OutOfMemoryBookException;
import com.kursx.smartbook.p211db.SimpleBookException;
import com.kursx.smartbook.shared.FileSystemStateManager;
import com.kursx.smartbook.shared.LanguageSpinnerAdapter;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.model.C15665SB;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Locale;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010!\u001a\u00020 2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u001b2\n\u0010\u0014\u001a\u00060\u001dj\u0002`\u001e2\u0006\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b#\u0010\u001aJ\u0015\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010'R\u0014\u0010)\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010'R\u0014\u0010-\u001a\u00020*8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\t¨\u00060"}, m150671d2 = {"Lcom/kursx/smartbook/book/text/SBSecurity;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "", "f", "()I", CampaignEx.JSON_KEY_AD_K, "Ljavax/crypto/spec/SecretKeySpec;", "l", "()Ljavax/crypto/spec/SecretKeySpec;", "", "j", "()[B", "Ljava/io/File;", C14170v8.h.f104164b, "Lcom/kursx/smartbook/shared/model/SB;", "e", "(Ljava/io/File;)Lcom/kursx/smartbook/shared/model/SB;", "Lcom/kursx/smartbook/book/text/Sb2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/io/File;)Lcom/kursx/smartbook/book/text/Sb2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/io/File;)Ljava/lang/String;", "", "correctMessages", "Ljava/lang/Exception;", "Lkotlin/Exception;", C13474fc.c.f100190b, "Lcom/kursx/smartbook/db/BookException;", "m", "(Ljava/util/List;Ljava/lang/Exception;Ljava/lang/String;)Lcom/kursx/smartbook/db/BookException;", "i", "data", "c", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "cr", "et", "Ljavax/crypto/Cipher;", "g", "()Ljavax/crypto/Cipher;", "cipher", "h", "decryptMode", "book-text_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SBSecurity {

    /* JADX INFO: renamed from: a */
    public static final SBSecurity f106033a = new SBSecurity();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final String cr = "cr";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final String et = "et";

    private SBSecurity() {
    }

    /* JADX INFO: renamed from: a */
    private final String m100344a() {
        return "UTF8";
    }

    /* JADX INFO: renamed from: f */
    private final int m100345f() {
        return 0;
    }

    /* JADX INFO: renamed from: g */
    private final Cipher m100346g() throws NoSuchPaddingException, NoSuchAlgorithmException {
        Cipher cipher = Cipher.getInstance(m100349k());
        Intrinsics.m151743i(cipher, "getInstance(...)");
        return cipher;
    }

    /* JADX INFO: renamed from: h */
    private final int m100347h() {
        return 2;
    }

    /* JADX INFO: renamed from: j */
    private final byte[] m100348j() {
        FileSystemStateManager.Companion companion = FileSystemStateManager.INSTANCE;
        String strM108289b = companion.m108289b();
        LanguageSpinnerAdapter.Companion companion2 = LanguageSpinnerAdapter.INSTANCE;
        String strM108332w = companion2.m108332w();
        Util util = Util.f118038a;
        String strM108589d = util.m108589d();
        String str = cr;
        String str2 = et;
        byte[] bytes = (strM108289b + strM108332w + strM108589d + str + str2 + companion.m108289b() + companion2.m108332w() + util.m108589d() + str + str2).getBytes(Charsets.UTF_8);
        Intrinsics.m151743i(bytes, "getBytes(...)");
        return bytes;
    }

    /* JADX INFO: renamed from: k */
    private final String m100349k() {
        String str = StringUtil.f107087a.m101059b() + Util.f118038a.m108589d() + LanguageSpinnerAdapter.INSTANCE.m108332w();
        Locale locale = Locale.getDefault();
        Intrinsics.m151743i(locale, "getDefault(...)");
        String upperCase = str.toUpperCase(locale);
        Intrinsics.m151743i(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    /* JADX INFO: renamed from: l */
    private final SecretKeySpec m100350l() {
        return new SecretKeySpec(m100348j(), m100349k());
    }

    /* JADX INFO: renamed from: b */
    public final String m100351b(File file) {
        String strM100355i;
        Intrinsics.m151744j(file, "file");
        try {
            try {
                strM100355i = m100355i(file);
                try {
                    return m100352c(strM100355i);
                } catch (Exception e3) {
                    e = e3;
                    String name = file.getName();
                    Intrinsics.m151743i(name, "getName(...)");
                    LoggerKt.m108355b(e, name);
                    if (strM100355i.length() > 10) {
                        String name2 = file.getName();
                        String strSubstring = strM100355i.substring(0, 10);
                        Intrinsics.m151743i(strSubstring, "substring(...)");
                        int length = strM100355i.length();
                        String strSubstring2 = strM100355i.substring(strM100355i.length() - 10);
                        Intrinsics.m151743i(strSubstring2, "substring(...)");
                        LoggerKt.m108355b(e, name2 + " : " + strSubstring + "-" + length + "-" + strSubstring2);
                    } else {
                        LoggerKt.m108356c(e, null, 2, null);
                    }
                    file.delete();
                    throw new SimpleBookException(com.kursx.smartbook.shared.R.string.f117585O, null, 2, null);
                }
            } catch (Exception e4) {
                e = e4;
                strM100355i = "";
            }
        } catch (IllegalArgumentException e5) {
            List listE = CollectionsKt.m151033e("bad base-64");
            String name3 = file.getName();
            Intrinsics.m151743i(name3, "getName(...)");
            throw m100356m(listE, e5, name3);
        } catch (OutOfMemoryError e6) {
            String name4 = file.getName();
            Intrinsics.m151743i(name4, "getName(...)");
            LoggerKt.m108355b(e6, name4);
            throw new OutOfMemoryBookException(e6);
        } catch (GeneralSecurityException e7) {
            List listQ = CollectionsKt.m151045q("pad block corrupted", "last block incomplete in decryption");
            String name5 = file.getName();
            Intrinsics.m151743i(name5, "getName(...)");
            throw m100356m(listQ, e7, name5);
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m100352c(String data) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.m151744j(data, "data");
        Cipher cipherM100346g = m100346g();
        cipherM100346g.init(m100347h(), m100350l());
        byte[] bArrDoFinal = cipherM100346g.doFinal(Base64.decode(data, m100345f()));
        Intrinsics.m151741g(bArrDoFinal);
        Charset charsetForName = Charset.forName(m100344a());
        Intrinsics.m151743i(charsetForName, "forName(...)");
        return new String(bArrDoFinal, charsetForName);
    }

    /* JADX INFO: renamed from: d */
    public final Sb2 m100353d(File file) {
        Intrinsics.m151744j(file, "file");
        if (!file.exists()) {
            throw BookNotFound.f107634d;
        }
        Object objM87082m = new Gson().m87082m(m100351b(file), Sb2.class);
        Intrinsics.m151743i(objM87082m, "fromJson(...)");
        return (Sb2) objM87082m;
    }

    /* JADX INFO: renamed from: e */
    public final C15665SB m100354e(File file) throws BookNotFound {
        Intrinsics.m151744j(file, "file");
        if (!file.exists()) {
            throw BookNotFound.f107634d;
        }
        Object objM87082m = new Gson().m87082m(m100351b(file), C15665SB.class);
        Intrinsics.m151743i(objM87082m, "fromJson(...)");
        return (C15665SB) objM87082m;
    }

    /* JADX INFO: renamed from: i */
    public final String m100355i(File file) throws IOException {
        Intrinsics.m151744j(file, "file");
        FileInputStream fileInputStream = new FileInputStream(file);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                fileInputStream.close();
                String string = sb.toString();
                Intrinsics.m151743i(string, "toString(...)");
                return string;
            }
            sb.append(line);
            sb.append(System.getProperty("line.separator"));
        }
    }

    /* JADX INFO: renamed from: m */
    public final BookException m100356m(List correctMessages, Exception e3, String fileName) {
        Intrinsics.m151744j(correctMessages, "correctMessages");
        Intrinsics.m151744j(e3, "e");
        Intrinsics.m151744j(fileName, "fileName");
        if (!CollectionsKt.m151126j0(correctMessages, e3.getMessage())) {
            LoggerKt.m108355b(e3, fileName);
        }
        return BrokenBookException.f107636d;
    }
}
