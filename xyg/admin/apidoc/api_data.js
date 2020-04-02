define({ "api": [
  {
    "type": "POST",
    "url": "/rest/attribute/category/list",
    "title": "list",
    "version": "1.0.0",
    "group": "AttributeCategoryController",
    "name": "list",
    "description": "<p>查询</p>",
    "parameter": {
      "fields": {
        "请求参数": [
          {
            "group": "请求参数",
            "type": "Number",
            "optional": false,
            "field": "pageSize",
            "description": ""
          },
          {
            "group": "请求参数",
            "type": "Number",
            "optional": false,
            "field": "pageNum",
            "description": ""
          }
        ],
        "请求体": [
          {
            "group": "请求体",
            "type": "Number",
            "optional": false,
            "field": "id",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "String",
            "optional": false,
            "field": "name",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "Number",
            "optional": false,
            "field": "attributeCount",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "Number",
            "optional": false,
            "field": "paramCount",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "String",
            "optional": false,
            "field": "version",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "String",
            "optional": false,
            "field": "createUser",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "String",
            "optional": false,
            "field": "createTime",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "String",
            "optional": false,
            "field": "updateUser",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "String",
            "optional": false,
            "field": "updateTime",
            "description": ""
          }
        ]
      },
      "examples": [
        {
          "title": "请求参数示例",
          "content": "pageSize=7966&pageNum=6769",
          "type": "json"
        },
        {
          "title": "请求体示例",
          "content": "{\"paramCount\":3133,\"createTime\":\"uX4kz\",\"name\":\"EIzTT4epF\",\"attributeCount\":7291,\"updateUser\":\"14ntA8\",\"createUser\":\"DOkD0oZnq9\",\"updateTime\":\"HxoQAf\",\"id\":8614,\"version\":\"X\"}",
          "type": "json"
        }
      ]
    },
    "success": {
      "fields": {
        "响应结果": [
          {
            "group": "响应结果",
            "type": "Number",
            "optional": false,
            "field": "pageNum",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "Number",
            "optional": false,
            "field": "pageSize",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "Number",
            "optional": false,
            "field": "total",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "Number",
            "optional": false,
            "field": "pages",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "Array",
            "optional": false,
            "field": "list",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "Number",
            "optional": false,
            "field": "list.id",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "String",
            "optional": false,
            "field": "list.name",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "Number",
            "optional": false,
            "field": "list.attributeCount",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "Number",
            "optional": false,
            "field": "list.paramCount",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "String",
            "optional": false,
            "field": "list.version",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "String",
            "optional": false,
            "field": "list.createUser",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "String",
            "optional": false,
            "field": "list.createTime",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "String",
            "optional": false,
            "field": "list.updateUser",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "String",
            "optional": false,
            "field": "list.updateTime",
            "description": ""
          }
        ]
      },
      "examples": [
        {
          "title": "响应结果示例",
          "content": "{\"total\":6983,\"pages\":9135,\"pageSize\":8402,\"list\":[{\"paramCount\":8874,\"createTime\":\"H1\",\"name\":\"ekw9vzWXpM\",\"attributeCount\":7762,\"updateUser\":\"bfF\",\"createUser\":\"Gj8J\",\"updateTime\":\"yZXHt\",\"id\":6167,\"version\":\"dMo8rPh\"}],\"pageNum\":5591}",
          "type": "json"
        }
      ]
    },
    "filename": "src/main/java/cn/xyg/admin/attribute/AttributeCategoryController.java",
    "groupTitle": "AttributeCategoryController",
    "sampleRequest": [
      {
        "url": "https://apidoc.free.beeceptor.com/rest/attribute/category/list"
      }
    ]
  },
  {
    "type": "get",
    "url": "/index/:userName",
    "title": "",
    "description": "<p>这只是一个测试的接口描述</p>",
    "name": "index",
    "parameter": {
      "fields": {
        "Parameter": [
          {
            "group": "Parameter",
            "type": "String",
            "optional": false,
            "field": "userName",
            "description": "<p>用户的姓名</p>"
          },
          {
            "group": "Parameter",
            "type": "Number",
            "optional": false,
            "field": "userAge",
            "description": "<p>用户的年龄</p>"
          }
        ]
      },
      "examples": [
        {
          "title": "Request-Example:",
          "content": "{\n    \"userName\":\"caojing\",\n    \"userAge\":12\n}",
          "type": "json"
        }
      ]
    },
    "group": "index",
    "error": {
      "fields": {
        "Error 4xx": [
          {
            "group": "Error 4xx",
            "optional": false,
            "field": "userNotFound",
            "description": "<p>The <code>id</code></p>"
          }
        ]
      }
    },
    "sampleRequest": [
      {
        "url": "https://apidoc.free.beeceptor.com/index"
      }
    ],
    "version": "0.0.0",
    "filename": "src/main/java/cn/xyg/admin/dict/DictController.java",
    "groupTitle": "index"
  },
  {
    "type": "POST",
    "url": "/index",
    "title": "查询地址",
    "name": "查询",
    "description": "<p>获取用户地址信息</p>",
    "group": "地址信息管理",
    "sampleRequest": [
      {
        "url": "https://apidoc.free.beeceptor.com/index13131"
      }
    ],
    "parameter": {
      "fields": {
        "Parameter": [
          {
            "group": "Parameter",
            "type": "String",
            "optional": true,
            "field": "firstname",
            "description": "<p>Optional Firstname of the User.</p>"
          },
          {
            "group": "Parameter",
            "type": "String",
            "optional": false,
            "field": "country",
            "defaultValue": "DE",
            "description": "<p>Mandatory with default value &quot;DE&quot;.</p>"
          }
        ],
        "Login 列表": [
          {
            "group": "Login 列表",
            "type": "String",
            "optional": true,
            "field": "userName",
            "description": "<p>用户名</p>"
          },
          {
            "group": "Login 列表",
            "type": "String",
            "optional": false,
            "field": "password",
            "description": "<p>用户名</p>"
          }
        ],
        "test 列表": [
          {
            "group": "test 列表",
            "type": "String",
            "optional": false,
            "field": "userName",
            "description": "<p>用户名</p>"
          },
          {
            "group": "test 列表",
            "type": "String",
            "optional": false,
            "field": "password",
            "description": "<p>用户名</p>"
          }
        ]
      },
      "examples": [
        {
          "title": "request-example",
          "content": "{\n        \"userName\": \"Eve\",\n        \"SAFASDF\":[{\n            \"ASDFASDF\":\"ASDFAS\",\n            \"ASDFASDF1\":\"ASDFAS\",\n            \"ASDFASDF2\":\"ASDFAS\",\n            \"ASDFASDF3\":\"ASDFAS\",\n            \"ASDFASDF4\":\"ASDFAS\"\n        }]\n}",
          "type": "json"
        }
      ]
    },
    "success": {
      "fields": {
        "Success 200": [
          {
            "group": "Success 200",
            "type": "String",
            "optional": false,
            "field": "userName",
            "description": "<p>用户名</p>"
          }
        ]
      },
      "examples": [
        {
          "title": "[{type}] [title]",
          "content": "example",
          "type": "json"
        }
      ]
    },
    "version": "0.0.0",
    "filename": "src/main/java/cn/xyg/admin/address/AddressController.java",
    "groupTitle": "地址信息管理"
  },
  {
    "type": "POST",
    "url": "/rest/address/list",
    "title": "查询地址信息返回list",
    "version": "1.0.0",
    "group": "地址管理",
    "name": "list",
    "parameter": {
      "fields": {
        "请求参数": [
          {
            "group": "请求参数",
            "type": "Number",
            "optional": false,
            "field": "pageSize",
            "description": ""
          },
          {
            "group": "请求参数",
            "type": "Number",
            "optional": false,
            "field": "pageNum",
            "description": ""
          }
        ],
        "请求体": [
          {
            "group": "请求体",
            "type": "Number",
            "optional": false,
            "field": "id",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "Number",
            "optional": false,
            "field": "userId",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "String",
            "optional": false,
            "field": "name",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "String",
            "optional": false,
            "field": "phoneNumber",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "Number",
            "optional": false,
            "field": "defaultStatus",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "String",
            "optional": false,
            "field": "postCode",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "String",
            "optional": false,
            "field": "province",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "String",
            "optional": false,
            "field": "city",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "String",
            "optional": false,
            "field": "region",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "String",
            "optional": false,
            "field": "detailAddress",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "String",
            "optional": false,
            "field": "version",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "String",
            "optional": false,
            "field": "createUser",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "String",
            "optional": false,
            "field": "createTime",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "String",
            "optional": false,
            "field": "updateUser",
            "description": ""
          },
          {
            "group": "请求体",
            "type": "String",
            "optional": false,
            "field": "updateTime",
            "description": ""
          }
        ]
      },
      "examples": [
        {
          "title": "请求参数示例",
          "content": "pageSize=1881&pageNum=9257",
          "type": "json"
        },
        {
          "title": "请求体示例",
          "content": "{\"city\":\"gN5\",\"updateUser\":\"pvyzj\",\"updateTime\":\"K3pzo\",\"userId\":275,\"version\":\"p53y\",\"defaultStatus\":6188,\"phoneNumber\":\"l\",\"province\":\"NjPYIDgEtj\",\"createTime\":\"mci\",\"name\":\"2\",\"detailAddress\":\"HX\",\"postCode\":\"SG\",\"createUser\":\"KdpKO\",\"id\":4778,\"region\":\"jFZUY8qdeO\"}",
          "type": "json"
        }
      ]
    },
    "success": {
      "fields": {
        "响应结果": [
          {
            "group": "响应结果",
            "type": "Number",
            "optional": false,
            "field": "pageNum",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "Number",
            "optional": false,
            "field": "pageSize",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "Number",
            "optional": false,
            "field": "total",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "Number",
            "optional": false,
            "field": "pages",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "Array",
            "optional": false,
            "field": "list",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "Number",
            "optional": false,
            "field": "list.id",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "Number",
            "optional": false,
            "field": "list.userId",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "String",
            "optional": false,
            "field": "list.name",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "String",
            "optional": false,
            "field": "list.phoneNumber",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "Number",
            "optional": false,
            "field": "list.defaultStatus",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "String",
            "optional": false,
            "field": "list.postCode",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "String",
            "optional": false,
            "field": "list.province",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "String",
            "optional": false,
            "field": "list.city",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "String",
            "optional": false,
            "field": "list.region",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "String",
            "optional": false,
            "field": "list.detailAddress",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "String",
            "optional": false,
            "field": "list.version",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "String",
            "optional": false,
            "field": "list.createUser",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "String",
            "optional": false,
            "field": "list.createTime",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "String",
            "optional": false,
            "field": "list.updateUser",
            "description": ""
          },
          {
            "group": "响应结果",
            "type": "String",
            "optional": false,
            "field": "list.updateTime",
            "description": ""
          }
        ]
      },
      "examples": [
        {
          "title": "响应结果示例",
          "content": "{\"total\":6035,\"pages\":9266,\"pageSize\":6135,\"list\":[{\"city\":\"UuJZ\",\"updateUser\":\"h7pdLDrnY\",\"updateTime\":\"Ig\",\"userId\":711,\"version\":\"IxfNtVy\",\"defaultStatus\":5847,\"phoneNumber\":\"rl10fjxx\",\"province\":\"l40ftLRhm\",\"createTime\":\"N9SrPL\",\"name\":\"c\",\"detailAddress\":\"uXF\",\"postCode\":\"uZN5\",\"createUser\":\"QF25\",\"id\":401,\"region\":\"BkpbvjF2Z4\"}],\"pageNum\":9542}",
          "type": "json"
        }
      ]
    },
    "filename": "src/main/java/cn/xyg/admin/address/AddressController.java",
    "groupTitle": "地址管理",
    "sampleRequest": [
      {
        "url": "https://apidoc.free.beeceptor.com/rest/address/list"
      }
    ]
  },
  {
    "type": "",
    "url": "/rest/test/asdf",
    "title": "测试接口一号",
    "name": "测试接口一号",
    "group": "测试组",
    "description": "<p>测试接口一号描述</p>",
    "parameter": {
      "fields": {
        "Parameter": [
          {
            "group": "Parameter",
            "type": "String",
            "optional": true,
            "field": "firstname",
            "description": "<p>Optional Firstname of the User.</p>"
          },
          {
            "group": "Parameter",
            "type": "String",
            "optional": false,
            "field": "country",
            "defaultValue": "DE",
            "description": "<p>Mandatory with default value &quot;DE&quot;.</p>"
          }
        ],
        "Login 列表": [
          {
            "group": "Login 列表",
            "type": "String",
            "optional": true,
            "field": "userName",
            "description": "<p>用户名</p>"
          },
          {
            "group": "Login 列表",
            "type": "String",
            "optional": false,
            "field": "password",
            "description": "<p>用户名</p>"
          }
        ],
        "test 列表": [
          {
            "group": "test 列表",
            "type": "String",
            "optional": false,
            "field": "userName",
            "description": "<p>用户名</p>"
          },
          {
            "group": "test 列表",
            "type": "String",
            "optional": false,
            "field": "password",
            "description": "<p>用户名</p>"
          }
        ]
      },
      "examples": [
        {
          "title": "request-example",
          "content": "{\n \"userName\": \"Eve\"\n}",
          "type": "json"
        }
      ]
    },
    "success": {
      "fields": {
        "Success 200": [
          {
            "group": "Success 200",
            "type": "String",
            "optional": false,
            "field": "userName",
            "description": "<p>用户名</p>"
          }
        ]
      },
      "examples": [
        {
          "title": "[{type}] [title]",
          "content": "example",
          "type": "json"
        }
      ]
    },
    "version": "0.0.0",
    "filename": "src/main/java/cn/xyg/admin/test/TestController.java",
    "groupTitle": "测试组",
    "sampleRequest": [
      {
        "url": "https://apidoc.free.beeceptor.com/rest/test/asdf"
      }
    ]
  }
] });
