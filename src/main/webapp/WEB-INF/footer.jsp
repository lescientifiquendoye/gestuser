        </div> <!-- End of content-wrapper -->
    </div> <!-- End of main-content -->

<script>
    (function () {
        const path = window.location.pathname;
        document.querySelectorAll('.nav-item[data-path]').forEach(function (item) {
            if (path.endsWith(item.dataset.path)) {
                item.classList.add('active');
            }
        });
    })();
</script>
</body>
</html>
