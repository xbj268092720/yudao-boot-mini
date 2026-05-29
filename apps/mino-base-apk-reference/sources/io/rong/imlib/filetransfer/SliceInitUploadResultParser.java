package io.rong.imlib.filetransfer;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* loaded from: classes2.dex */
public class SliceInitUploadResultParser extends DefaultHandler {
    private String TAG_UPLOAD_ID = "UploadId";
    private String tagName = null;
    private String uploadId;

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        if (this.TAG_UPLOAD_ID.equals(qName)) {
            this.tagName = this.TAG_UPLOAD_ID;
        }
        super.startElement(uri, localName, qName, attributes);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String uri, String localName, String qName) throws SAXException {
        this.tagName = null;
        super.endElement(uri, localName, qName);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] ch, int start, int length) throws SAXException {
        if (this.TAG_UPLOAD_ID.equals(this.tagName)) {
            this.uploadId = new String(ch, start, length);
        }
        super.characters(ch, start, length);
    }

    public String getUploadId() {
        return this.uploadId;
    }
}
