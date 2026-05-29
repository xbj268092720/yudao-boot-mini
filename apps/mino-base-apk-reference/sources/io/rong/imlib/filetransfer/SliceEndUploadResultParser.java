package io.rong.imlib.filetransfer;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* loaded from: classes2.dex */
public class SliceEndUploadResultParser extends DefaultHandler {
    private String TAG_LOCATION = "Location";
    private String tagName = null;
    private String url;

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        if (this.TAG_LOCATION.equals(qName)) {
            this.tagName = this.TAG_LOCATION;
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
        if (this.TAG_LOCATION.equals(this.tagName)) {
            this.url = new String(ch, start, length);
        }
        super.characters(ch, start, length);
    }

    public String getUrl() {
        return this.url;
    }
}
