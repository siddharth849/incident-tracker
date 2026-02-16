angular.module("incidentApp")
.controller("ListController", function ($scope, IncidentService, $timeout) {

    $scope.incidents = [];
    $scope.page = 0;
    $scope.size = 10;
    $scope.totalPages = 0;

    $scope.sortBy = "createdAt";
    $scope.direction = "desc";

    $scope.search = "";
    var searchTimeout;

    $scope.loading = false;

    $scope.load = function () {

        $scope.loading = true;

        IncidentService.getIncidents({
            page: $scope.page,
            size: $scope.size,
            search: $scope.search,
            sortBy: $scope.sortBy,
            direction: $scope.direction
        }).then(function (response) {

            $scope.incidents = response.data.content;
            $scope.totalPages = response.data.totalPages;
            $scope.loading = false;

        }).catch(function () {
            $scope.loading = false;
        });
    };

    $scope.changePage = function (p) {
        $scope.page = p;
        $scope.load();
    };

    $scope.sort = function (field) {
        $scope.sortBy = field;
        $scope.direction = ($scope.direction === "asc") ? "desc" : "asc";
        $scope.load();
    };

    $scope.searchChanged = function () {
        if (searchTimeout) {
            $timeout.cancel(searchTimeout);
        }

        searchTimeout = $timeout(function () {
            $scope.page = 0;
            $scope.load();
        }, 500);
    };

    // Initial Load
    $scope.load();

});
