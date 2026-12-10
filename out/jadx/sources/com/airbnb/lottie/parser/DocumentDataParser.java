package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes8.dex */
public class DocumentDataParser implements ValueParser<DocumentData> {

    /* JADX INFO: renamed from: a */
    public static final DocumentDataParser f51677a = new DocumentDataParser();

    /* JADX INFO: renamed from: b */
    private static final JsonReader.Options f51678b = JsonReader.Options.m44259a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of");

    private DocumentDataParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DocumentData mo44176a(JsonReader jsonReader, float f3) {
        DocumentData.Justification justification = DocumentData.Justification.CENTER;
        jsonReader.mo44244c();
        DocumentData.Justification justification2 = justification;
        String strMo44252l = null;
        String strMo44252l2 = null;
        float fMo44249i = 0.0f;
        int iMo44250j = 0;
        float fMo44249i2 = 0.0f;
        float fMo44249i3 = 0.0f;
        int iM44201d = 0;
        int iM44201d2 = 0;
        float fMo44249i4 = 0.0f;
        boolean zMo44248h = true;
        while (jsonReader.mo44247g()) {
            switch (jsonReader.mo44255q(f51678b)) {
                case 0:
                    strMo44252l = jsonReader.mo44252l();
                    break;
                case 1:
                    strMo44252l2 = jsonReader.mo44252l();
                    break;
                case 2:
                    fMo44249i = (float) jsonReader.mo44249i();
                    break;
                case 3:
                    int iMo44250j2 = jsonReader.mo44250j();
                    justification2 = DocumentData.Justification.CENTER;
                    if (iMo44250j2 <= justification2.ordinal() && iMo44250j2 >= 0) {
                        justification2 = DocumentData.Justification.values()[iMo44250j2];
                    }
                    break;
                case 4:
                    iMo44250j = jsonReader.mo44250j();
                    break;
                case 5:
                    fMo44249i2 = (float) jsonReader.mo44249i();
                    break;
                case 6:
                    fMo44249i3 = (float) jsonReader.mo44249i();
                    break;
                case 7:
                    iM44201d = JsonUtils.m44201d(jsonReader);
                    break;
                case 8:
                    iM44201d2 = JsonUtils.m44201d(jsonReader);
                    break;
                case 9:
                    fMo44249i4 = (float) jsonReader.mo44249i();
                    break;
                case 10:
                    zMo44248h = jsonReader.mo44248h();
                    break;
                default:
                    jsonReader.mo44256r();
                    jsonReader.mo44257s();
                    break;
            }
        }
        jsonReader.mo44246e();
        return new DocumentData(strMo44252l, strMo44252l2, fMo44249i, justification2, iMo44250j, fMo44249i2, fMo44249i3, iM44201d, iM44201d2, fMo44249i4, zMo44248h);
    }
}
