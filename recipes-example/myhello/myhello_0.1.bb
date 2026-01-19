DESCRIPTION = "Simple Hello World Application"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://hello_world.c \
	   file://ReadMe.txt"

S= "${WORKDIR}"
RDEPENDS_${PN} = "pciutils"
#DEPENDS = "mydynamic"
do_compile() {

	bberror "Fatal error"
	bbplain "plain Message"
	bbdebug 1 "Debugging Messgae 1"
	bbdebug 2 "Debugging Message 2"
	bbdebug 3 "Debugging Message 3"
	bbnote "Compilation Started"
	${CC} hello_world.c ${LDFLAGS} -o hello 
	bbnote "Compilation Terminated"
}

do_install() {

	bbwarn "Installation Started"
	install -d ${D}${bindir}
	install -m 0755 hello ${D}${bindir}
	install -d ${D}${docdir}
	install -m 0644 ReadMe.txt ${D}${docdir}
	bbwarn "Installation Ended"
}

#FILES:${PN} += "${bindir}/hello"
#FILES:${PN}-dbg += "${bindir}/hello"
#FILES:${PN}-jay = "${docdir}/ReadMe.txt"

#PACKAGES = "${PN} ${PN}-dbg ${PN}-jay"

	
 
