SUMMARY = "LVGL Automotive Cluster GUI"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = " \
    gitsm://github.com/DanielDiazPlaton/ACC-cluster-GUI.git;protocol=https;branch=Develop \
    file://cluster-gui.service \
"
SRCREV = "${AUTOREV}"

S = "${WORKDIR}/git"

inherit cmake systemd

SYSTEMD_PACKAGES = "${PN}"
SYSTEMD_SERVICE:${PN} = "cluster-gui.service"
SYSTEMD_AUTO_ENABLE:${PN} = "enable"

do_install:append() {
    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/cluster-gui.service ${D}${systemd_system_unitdir}/cluster-gui.service
}

FILES:${PN} += "${systemd_system_unitdir}"